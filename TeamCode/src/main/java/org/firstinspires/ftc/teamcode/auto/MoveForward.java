////package org.firstinspires.ftc.teamcode.auto;
//
//import com.qualcomm.robotcore.eventloop.opmode.OpMode;
//import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
//import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
//import com.qualcomm.robotcore.hardware.DcMotor;
//
//@Autonomous(name="MoveForward", group="2026")
//public class MoveForward extends LinearOpMode
//{
//    //power levels
//    private static double intakePower = 1;
//    private static double outtakePower = 0.73;
//    private static double transferPower = 0.6;
//    private static double movePower = 0.1;
//    //motors
//    private DcMotor fr;
//    private DcMotor fl;
//    private DcMotor br;
//    private DcMotor bl;
//
//    private DcMotor i;
//    private DcMotor o;
//    private DcMotor t;
//
//    @Override
//    public void runOpMode() throws InterruptedException
//    {
//        fr  = hardwareMap.get(DcMotor.class, "fr");
//        fl = hardwareMap.get(DcMotor.class, "fl");
//        br  = hardwareMap.get(DcMotor.class, "br");
//        bl = hardwareMap.get(DcMotor.class, "bl");
//
//        i = hardwareMap.get(DcMotor.class, "i");
//        o = hardwareMap.get(DcMotor.class, "o");
//        t = hardwareMap.get(DcMotor.class, "t");
//        //turret = hardwareMap.get(Servo.class, "turret");
//
//        fr.setDirection(DcMotor.Direction.REVERSE);
//        br.setDirection(DcMotor.Direction.REVERSE);
////        i.setDirection(DcMotor.Direction.REVERSE);
////        o.setDirection(DcMotor.Direction.REVERSE);
//        t.setDirection(DcMotor.Direction.REVERSE);
//        fr.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//        fl.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//        br.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//        bl.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//        fr.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
//        fl.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
//        br.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
//        bl.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
//        fr.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//        fl.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//        br.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//        bl.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//
//        // Tell the driver that initialization is complete.
//        telemetry.addData("Status", "Hardware initialized");
//
//        waitForStart();
//        if (isStarted())
//        {
////            t.setPower(transferPower);
////            o.setPower(outtakePower);
////            sleep(2000);
////            t.setPower(0);
////            o.setPower(0);
//
//            fr.setPower(movePower);
//            fl.setPower(movePower);
//            br.setPower(movePower);
//            bl.setPower(movePower);
//            sleep(500);
//            fr.setPower(0);
//            fl.setPower(0);
//            br.setPower(0);
//            bl.setPower(0);
//        }
//    }
//}
