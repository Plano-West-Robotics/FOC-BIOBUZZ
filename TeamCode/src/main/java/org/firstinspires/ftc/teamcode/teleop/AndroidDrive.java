package org.firstinspires.ftc.teamcode.teleop;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.DcMotor;

import org.firstinspires.ftc.teamcode.control.Analog;
import org.firstinspires.ftc.teamcode.control.Button;
import org.firstinspires.ftc.teamcode.control.Gamepads;
import org.firstinspires.ftc.teamcode.hardware.Hardware;
import org.firstinspires.ftc.teamcode.subsystems.Intake;
import org.firstinspires.ftc.teamcode.subsystems.Outtake;
import org.firstinspires.ftc.teamcode.subsystems.Transfer;
import org.firstinspires.ftc.teamcode.subsystems.Turret;

@TeleOp(name="BackupDrive", group="2026")
public class AndroidDrive extends OpMode
{
    private static int SPEED = 1; //drivetrain speed
    private static int TURN_SPEED = 1;
    private Intake intake;
    private Outtake outtake;
    private Transfer transfer;
    private Turret turret;
    private Hardware hardware;
    private Gamepads gamepads;
    private double GAMEPAD_THRESHOLD = 0.1;

    /*
     * Code to run ONCE when the driver hits INIT
     */
    @Override
    public void init() {
        telemetry.addData("Status", "Initialized");

        hardware = new Hardware(hardwareMap);
        intake = new Intake(hardware);
        outtake = new Outtake(hardware);
        transfer = new Transfer(hardware);
        turret = new Turret(hardware);
        gamepads = new Gamepads(gamepad1, gamepad2);

        // Tell the driver that initialization is complete.
        telemetry.addData("Status", "Hardware initialized");
    }

    /*
     * Code to run REPEATEDLY after the driver hits INIT, but before they hit START
     */
    @Override
    public void init_loop() {
    }

    /*
     * Code to run ONCE when the driver hits START
     */
    @Override
    public void start() {
    }

    /*
     * Code to run REPEATEDLY after the driver hits START but before they hit STOP
     */
    @Override
    public void loop()
    {
        drivetrain();
        controls();
        gamepads.update(gamepad1, gamepad2);
    } //end of loop()

    public void drivetrain()
    {
        //drivetrain
        //https://gm0.org/en/latest/docs/software/tutorials/mecanum-drive.html
        //forward flipped
        double forwardY = gamepad1.left_stick_y;
        double strafeX = -gamepad1.left_stick_x * 1.1;
        double turn = -gamepad1.right_stick_x * TURN_SPEED;

        double denominator = Math.max(Math.abs(forwardY) + Math.abs(strafeX) + Math.abs(turn), 1);
        double frPower = SPEED * (forwardY - strafeX - turn) / denominator;
        double flPower = SPEED * (forwardY + strafeX + turn) / denominator;
        double brPower = SPEED * (forwardY + strafeX - turn) / denominator;
        double blPower = SPEED * (forwardY - strafeX + turn) / denominator;

        hardware.drivetrainSetPower(frPower, flPower, brPower, blPower);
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

        //turret right
        if (gamepads.isPressed(Button.GP2_DPAD_RIGHT))
        {
            turret.moveRight();
        }

        //turret left
        if (gamepads.isPressed(Button.GP2_DPAD_LEFT))
        {
            turret.moveLeft();
        }

        //B toggle arm flower intake
        if (gamepads.justPressed(Button.GP2_B))
        {
            intake.toggleArm();
        }
    }
    /*
     * Code to run ONCE after the driver hits STOP
     */
    @Override
    public void stop() {
    }

}
