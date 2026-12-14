package org.firstinspires.ftc.teamcode.hardware;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;
import org.firstinspires.ftc.teamcode.hardware.wrappers.MotorWrapper;
import org.firstinspires.ftc.teamcode.hardware.wrappers.CRServoWrapper;
import org.firstinspires.ftc.teamcode.hardware.wrappers.ServoWrapper;

public class Hardware
{
    public MotorWrapper fr, fl, br, bl;
    public MotorWrapper intakeMotor;
    public MotorWrapper outtakeMotor;
    public MotorWrapper transferMotor;
    public ServoWrapper turretServo1, turretServo2, arm;
    public MotorWrapper[] motors;
    public Hardware(HardwareMap hardwareMap)
    {
        fr = new MotorWrapper(hardwareMap, "fr", false);
        fl = new MotorWrapper(hardwareMap, "fl", false);
        br = new MotorWrapper(hardwareMap, "br", false);
        bl = new MotorWrapper(hardwareMap, "bl", false);

        //=encoder
        intakeMotor = new MotorWrapper(hardwareMap, "i", false); //=
        outtakeMotor = new MotorWrapper(hardwareMap, "o", false);
        transferMotor = new MotorWrapper(hardwareMap, "t", false);
        turretServo1 = new ServoWrapper(hardwareMap,  "turret1");
        turretServo2 = new ServoWrapper(hardwareMap,  "turret2");
        arm = new ServoWrapper(hardwareMap,  "arm");

        //reverse
        fr.reverse();
        br.reverse();
        intakeMotor.reverse();
        outtakeMotor.reverse();

        motors = new MotorWrapper[] {fr, fl, br, bl};

        for (MotorWrapper motor : motors)
        {
            motor.noEncoder();
        }
    }

    public void drivetrainSetPower(double frPower, double flPower, double brPower, double blPower)
    {
        fr.setPower(frPower);
        fl.setPower(flPower);
        br.setPower(brPower);
        bl.setPower(blPower);
    }
}
