package org.firstinspires.ftc.teamcode.auto;

import static com.pedropathing.api.Paths.line;
import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import com.pedropathing.api.Paths;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Scheduler;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.hardware.Hardware;
import org.firstinspires.ftc.teamcode.pedro.Constants;
import org.firstinspires.ftc.teamcode.subsystems.Outtake;
import org.firstinspires.ftc.teamcode.subsystems.Transfer;

@Autonomous(name="TestAuto", group="2026")
public class TestAuto extends OpMode
{
    private static final int shootTime = 2000;
    private static final double PRELOAD_POWER = 0.775;

    //hardware and stuff
    Hardware hardware;
    Outtake outtake;
    Transfer transfer;

    //poses
    private Follower follower;
    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(55, 8, 90);
    private final Pose path1 = poseFactory.of(12, 90, 90);
    private final Pose path1Control1 = poseFactory.of(20.7401, 47.3544, 0);

    //paths
    public Path path1() {
        return Paths.curve(start, path1Control1, path1).constant(path1);
    }

    @Override
    public final void init()
    {
        hardware = new Hardware(hardwareMap);
        outtake = new Outtake(hardware);
        transfer = new Transfer(hardware);

        Scheduler.reset();
        follower = Constants.create(hardwareMap);
        follower.setPose(start);
        telemetry.update();
    }

//    @Override
//    public final void init_loop()
//    {
//        telemetry.update();
//    }

    @Override
    public final void start()
    {
        schedule(autoRoutine());
//        schedule(follow(follower, park()));
    }

    @Override
    public final void loop()
    {
        follower.update();
        Scheduler.execute();
        telemetry.update();
    }

    public Command autoRoutine()
    {
        return sequential(
                shootPreload(),
                follow(follower, path1())

        );
    }

    //commands
    Command shootPreload()
    {
        return sequential(
                transfer.spinTransfer(true),
                outtake.setOuttakePower(PRELOAD_POWER),
                waitMs(shootTime),
                transfer.spinTransfer(false),
                outtake.spinOuttake(false)
        );
    }
}
