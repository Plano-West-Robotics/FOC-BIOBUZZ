//import com.qualcomm.robotcore.eventloop.opmode.Disabled;
//import com.qualcomm.robotcore.hardware.CRServo;
//import com.qualcomm.robotcore.eventloop.opmode.OpMode;
//import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
//import com.qualcomm.robotcore.hardware.DcMotor;
//import com.qualcomm.robotcore.hardware.PIDFCoefficients;
//import com.qualcomm.robotcore.hardware.Servo;
//import com.qualcomm.robotcore.util.ElapsedTime;
//import com.qualcomm.robotcore.util.Range;
//
////hold A - reverse intake/transfer
////press B - flower intake
////press Y - stopper
////press X - blocker (needs motor encoder)
////for OnBot
//@TeleOp(name="SinglePlayerDrive", group="2026")
//public class SinglePlayerDrive extends OpMode
//{
//    //drivetrain
//    private static double SPEED = 1;
//    private static double TURN_SPEED = 1;
//
//    //power levels
//    private static double intakePower = 1;
//    private static double outtakePower = 0.725;
//    private static double transferPower = 0.6;
//    private static double turretPower = 0.1;
//    private static double turretStep = 0.01;
//    private static double OUTTAKE_STEP = 0.025;
//    //
//    private static double ARM_UP = 0.7;
//
//    private static double ARM_DOWN = 0.15;
//    private static double STOPPER_STOP = 0.55;
//    private static double STOPPER_GO = 0.3;
//    private static int BLOCKER_DOWN = 0;
//    private static int BLOCKER_UP = 1000;
//
//    // Declare OpMode members.
//    private ElapsedTime runtime = new ElapsedTime();
//    //private DcMotor leftDrive = null;
//    //private DcMotor rightDrive = null;
//
//    //motors
//    private DcMotor fr;
//    private DcMotor fl;
//    private DcMotor br;
//    private DcMotor bl;
//
//    private DcMotor i;
//    private DcMotor o;
//    private DcMotor t;
//    private Servo turret1;
//    private Servo arm, stopper;
//    //private Servo turret2;
//    private DcMotor blocker;
//
//    //gamepad
//    boolean prevRT, currRT = false;
//    boolean prevLT, currLT = false;
//    boolean prevRB, currRB = false;
//    boolean prevLB, currLB = false;
//    boolean prevA = false;
//    boolean currA = false;
//    boolean prevDpadRight = false;
//    boolean currDpadRight = false;
//    boolean prevDpadLeft = false;
//    boolean currDpadLeft = false;
//    boolean prevB, currB = false;
//    boolean prevY, currY, prevX, currX = false;
//    boolean prevDpadUp, currDpadUp, prevDpadDown, currDpadDown = false;
//    private double oldIntakePower, oldTransferPower;
//
//    private double turretPosition = 1;
//    private boolean blockerUp;
//
//    /*
//     * Code to run ONCE when the driver hits INIT
//     */
//    @Override
//    public void init() {
//        telemetry.addData("Status", "Initialized");
//
//        // Initialize the hardware variables. Note that the strings used here as parameters
//        // to 'get' must correspond to the names assigned during the robot configuration
//        // step (using the FTC Robot Controller app on the phone).
//        fr  = hardwareMap.get(DcMotor.class, "fr");
//        fl = hardwareMap.get(DcMotor.class, "fl");
//        br  = hardwareMap.get(DcMotor.class, "br");
//        bl = hardwareMap.get(DcMotor.class, "bl");
//
//        i = hardwareMap.get(DcMotor.class, "i");
//        o = hardwareMap.get(DcMotor.class, "o");
//        t = hardwareMap.get(DcMotor.class, "t");
//        turret1 = hardwareMap.get(Servo.class, "turret");
//        arm = hardwareMap.get(Servo.class, "arm");
//        stopper = hardwareMap.get(Servo.class, "stopper");
//        blocker = hardwareMap.get(DcMotor.class, "blocker");
//        //turret2 = hardwareMap.get(Servo.class, "turret2");
//
//        //    fr.setDirection(DcMotor.Direction.REVERSE);
//        //    br.setDirection(DcMotor.Direction.REVERSE);
//        i.setDirection(DcMotor.Direction.REVERSE);
//        o.setDirection(DcMotor.Direction.REVERSE);
//        // t.setDirection(DcMotor.Direction.REVERSE);
//        blocker.setTargetPosition(BLOCKER_DOWN);
//        blocker.setMode(DcMotor.RunMode.RUN_TO_POSITION);
//        blockerUp = false;
//
//        // Tell the driver that initialization is complete.
//        telemetry.addData("Status", "Hardware initialized");
//    }
//
//    /*
//     * Code to run REPEATEDLY after the driver hits INIT, but before they hit START
//     */
//    @Override
//    public void init_loop() {
//    }
//
//    /*
//     * Code to run ONCE when the driver hits START
//     */
//    @Override
//    public void start() {
//        runtime.reset();
//
//        fr.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//        fl.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//        br.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//        bl.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//
//        telemetry.addData("Encoders reset", "");
//        telemetry.update();
//
////        fr.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
////        fl.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
////        br.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
////        bl.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
//        fr.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//        fl.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//        br.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//        bl.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//
//        telemetry.addData("Motors set to run using encoder", "");
//        telemetry.update();
//
//        fr.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//        fl.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//        br.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//        bl.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//
//        // o.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
//
//        telemetry.addData("Zero power behavior set to brake", "");
//        telemetry.update();
//    }
//
//    /*
//     * Code to run REPEATEDLY after the driver hits START but before they hit STOP
//     */
//    @Override
//    public void loop() {
//        //drivetrain
//        //https://gm0.org/en/latest/docs/software/tutorials/mecanum-drive.html
//        //forward flipped
//        double forwardY = -gamepad1.left_stick_y;
//        double strafeX = -gamepad1.left_stick_x * 1.1;
//        double turn = gamepad1.right_stick_x * TURN_SPEED;
//
//        double denominator = Math.max(Math.abs(forwardY) + Math.abs(strafeX) + Math.abs(turn), 1);
//        double frPower = SPEED * (forwardY - strafeX - turn) / denominator;
//        double flPower = SPEED * (-forwardY + strafeX - turn) / denominator;
//        double brPower = SPEED * (forwardY + strafeX - turn) / denominator;
//        double blPower = SPEED * (-forwardY - strafeX - turn) / denominator;
//
//        // telemetry.addData("Forward Y: ", forwardY);
//        // telemetry.addData("Strafe X: ", strafeX);
//        // telemetry.addData("Turn: ", turn);
//        // telemetry.addData("Denominator: ", denominator);
//        // telemetry.addData("fr Power: ", frPower);
//        // telemetry.update();
//
//        fr.setPower(frPower);
//        fl.setPower(flPower);
//        br.setPower(brPower);
//        bl.setPower(blPower);
//
//        boolean left_trigger_pressed = gamepad1.left_trigger > 0.1;
//        boolean right_trigger_pressed = gamepad1.right_trigger > 0.1;
//
//        //left trigger intake hold
//        prevLT = currLT;
//        currLT = left_trigger_pressed;
//        if (currLT && !prevLT)
//        {
//            i.setPower(intakePower);
//        }
//        else if (prevLT && !currLT)
//        {
//            i.setPower(0);
//        }
//
//        //right trigger outtake toggle switch
//        prevRT = currRT;
//        currRT = right_trigger_pressed;
//        if (currRT && !prevRT)
//        {
//            if (o.getPower() == 0)
//            {
//                o.setPower(outtakePower);
//            }
//            else
//            {
//                o.setPower(0);
//            }
//        }
//
//        //left bumper transfer hold
//        prevLB = currLB;
//        currLB = gamepad1.left_bumper;
//        if (currLB && !prevLB)
//        {
//            t.setPower(transferPower);
//        }
//        else if (prevLB && !currLB)
//        {
//            t.setPower(0);
//        }
//
//        //right bumper both intake and transfer hold
//        prevRB = currRB;
//        currRB = gamepad1.right_bumper;
//        if (currRB && !prevRB)
//        {
//            i.setPower(intakePower);
//            t.setPower(transferPower);
//        }
//        else if (prevRB && !currRB)
//        {
//            i.setPower(0);
//            t.setPower(0);
//        }
//
//        //A hold backward
//        prevA = currA;
//        currA = gamepad1.a;
//        if (currA && !prevA)
//        {
//            oldIntakePower = i.getPower();
//            oldTransferPower = t.getPower();
//            i.setPower(-intakePower);
//            t.setPower(-transferPower);
//        }
//        else if (prevA && !currA) {
//            //resets power back to what it was before holding A
//            i.setPower(oldIntakePower);
//            t.setPower(oldTransferPower);
//        }
//
//        //turret hold right
//        prevDpadRight = currDpadRight;
//        currDpadRight = gamepad1.dpad_right;
//        if (currDpadRight)
//        {
//            if (turretPosition < 1)
//            {
//                turretPosition += turretStep;
//            }
//        }
//        // else if (prevDpadRight && !currDpadRight) {
//        //     // turret1.setPower(0);
//        //     // turret2.setPower(0);
//        // }
//
//        //turret hold left
//        prevDpadLeft = currDpadLeft;
//        currDpadLeft = gamepad1.dpad_left;
//        if (currDpadLeft)
//        {
//            if (turretPosition > 0)
//            {
//                turretPosition -= turretStep;
//            }
//        }
//        turret1.setPosition(turretPosition);
//        //turret2.setPosition(turretPosition);
//
//        telemetry.addData("Turret target position", turretPosition);
//        telemetry.addData("Turret 1 position", turret1.getPosition());
//        //telemetry.addData("Turret 2 position", turret2.getPosition());
//
//        //B arm flower intake toggle switch
//        prevB = currB;
//        currB = gamepad1.b;
//        if (currB && !prevB)
//        {
//            if (arm.getPosition() == ARM_DOWN)
//            {
//                arm.setPosition(ARM_UP);
//            }
//            else
//            {
//                arm.setPosition(ARM_DOWN);
//            }
//        }
//
//        //right trigger outtake toggle switch
//        prevRT = currRT;
//        currRT = right_trigger_pressed;
//        if (currRT && !prevRT)
//        {
//            if (o.getPower() == 0)
//            {
//                o.setPower(outtakePower);
//            }
//            else
//            {
//                o.setPower(0);
//            }
//        }
//
//        //Y stopper toggle switch
//        prevY = currY;
//        currY = gamepad1.y;
//        if (currY && !prevY)
//        {
//            if (stopper.getPosition() == STOPPER_GO)
//            {
//                stopper.setPosition(STOPPER_STOP);
//            }
//            else
//            {
//                stopper.setPosition(STOPPER_GO);
//            }
//        }
//
//        //dpad up / down outtake step
//        prevDpadDown = currDpadDown;
//        currDpadDown = gamepad1.dpad_down;
//        if (currDpadDown && !prevDpadDown)
//        {
//            if (outtakePower > 0)
//                outtakePower -= OUTTAKE_STEP;
//        }
//        prevDpadUp = currDpadUp;
//        currDpadUp = gamepad1.dpad_up;
//        if (currDpadUp && !prevDpadUp)
//        {
//            if (outtakePower < 1)
//                outtakePower += OUTTAKE_STEP;
//        }
//
//        //X blocker press to switch (need encoder)
//        prevX = currX;
//        currX = gamepad1.x;
//        if (currX && !prevX)
//        {
//            if (blockerUp)
//            {
//                blocker.setTargetPosition(BLOCKER_DOWN);
//            }
//            else
//            {
//                blocker.setTargetPosition(BLOCKER_UP);
//            }
//        }
//
//        telemetry.addData("Outtake power: ", outtakePower);
//        telemetry.addData("Flower servo position: ", arm.getPosition());
//        telemetry.addData("Stopper servo position: ", stopper.getPosition());
//    } //end of loop()
//
//    /*
//     * Code to run ONCE after the driver hits STOP
//     */
//    @Override
//    public void stop() {
//    }
//
//}