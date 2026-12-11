package org.firstinspires.ftc.teamcode.teleop;

import static org.firstinspires.ftc.teamcode.control.Button.*;

import com.pedropathing.follower.Follower;
import com.pedropathing.follower.ManualDrive;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.control.Analog;
import org.firstinspires.ftc.teamcode.control.Button;
import org.firstinspires.ftc.teamcode.control.Gamepads;
import org.firstinspires.ftc.teamcode.hardware.Hardware;
import org.firstinspires.ftc.teamcode.pedro.Constants;
import org.firstinspires.ftc.teamcode.subsystems.Intake;
import org.firstinspires.ftc.teamcode.subsystems.Outtake;
import org.firstinspires.ftc.teamcode.subsystems.Transfer;
import org.firstinspires.ftc.teamcode.subsystems.Turret;


@Disabled
//@TeleOp(name="PedroDrive", group="2026")
public class PedroDrive extends OpMode {

    private double GAMEPAD_THRESHOLD = 0.1;
    private Pose RED_GOAL_FRONT = new Pose(57.7, 52);
    private Pose RED_GOAL_BACK = new Pose(57.7, 90);
    private Follower follower;
    private Gamepads gamepads;
    private Pose target;
    private Intake intake;
    private Outtake outtake;
    private Transfer transfer;
    private Turret turret;
    private Hardware hardware;

    @Override
    public void init() {
        follower = Constants.create(hardwareMap);
        gamepads = new Gamepads(gamepad1, gamepad2);
    }

    @Override
    public void loop() {
        ManualDrive.driveOrHold(
                follower,
                //flip all 3 if needed
                gamepad1.left_stick_y,
                -gamepad1.left_stick_x,
                -gamepad1.right_stick_x
        );

        //aim at front goal
        if (gamepads.justPressed(GP2_X))
        {
            aimTurret(RED_GOAL_FRONT);
        }

        //aim at back goal
        if (gamepads.justPressed(GP2_Y))
        {
            aimTurret(RED_GOAL_BACK);
        }

        //TODO relocalization?

        controls();
        follower.update();
    }

    public void aimTurret(Pose target)
    {
        Pose robotPos = follower.pose();
        //find angle to goal
        double angle = Math.atan2(target.y() - robotPos.y(), target.x() - robotPos.x());
        if (angle < 0)
        {
            angle += 2 * Math.PI;
        }
        //set turret
        turret.setAngle(angle);
    }
    public void controls()
    {
        //left trigger intake hold
        if (gamepads.justEnteredThreshold(Analog.GP2_LEFT_TRIGGER, GAMEPAD_THRESHOLD))
        {
            intake.setIntakeOn(true);
        }
        if (gamepads.justExitedThreshold(Analog.GP2_LEFT_TRIGGER, GAMEPAD_THRESHOLD))
        {
            intake.setIntakeOn(false);
        }

        //right trigger outtake toggle
        if (gamepads.justEnteredThreshold(Analog.GP2_RIGHT_TRIGGER, GAMEPAD_THRESHOLD))
        {
            outtake.toggleOuttake();
        }

        //left bumper transfer hold
        if (gamepads.justPressed(Button.GP2_LEFT_BUMPER))
        {
            transfer.setTransferOn(true);
        }
        if (gamepads.justReleased(Button.GP2_LEFT_BUMPER))
        {
            transfer.setTransferOn(false);
        }

        //right bumper both intake and transfer hold
        if (gamepads.justPressed(Button.GP2_RIGHT_BUMPER))
        {
            intake.setIntakeOn(true);
            transfer.setTransferOn(true);
        }
        if (gamepads.justReleased(Button.GP2_RIGHT_BUMPER))
        {
            intake.setIntakeOn(false);
            transfer.setTransferOn(false);
        }

        //A hold backward
        if (gamepads.justPressed(Button.GP2_RIGHT_BUMPER))
        {
            intake.setIntakeOnBackward(true);
            transfer.setTransferOnBackward(true);
        }
        if (gamepads.justReleased(Button.GP2_RIGHT_BUMPER))
        {
            intake.setIntakeOnBackward(false);
            transfer.setTransferOnBackward(false);
        }
    }
}