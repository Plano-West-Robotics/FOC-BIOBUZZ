package org.firstinspires.ftc.teamcode.subsystems;

import org.firstinspires.ftc.teamcode.hardware.Hardware;
import org.firstinspires.ftc.teamcode.hardware.wrappers.MotorWrapper;
import org.firstinspires.ftc.teamcode.hardware.wrappers.ServoWrapper;

public class Intake {
    public static final double INTAKE_POWER = 1;
    public static final double ARM_UP = 0.5;
    public static final double ARM_DOWN = 0;
    public MotorWrapper intakeMotor;
    public ServoWrapper arm;
    public boolean up;

    public Intake(Hardware hardware)
    {
        intakeMotor = hardware.intakeMotor;
        arm = hardware.arm;
        up = false;
    }

    /**
     * turns intake on if it is off and off if it is on
     */
    public void toggleIntake()
    {
        if (intakeMotor.getPower() == 0)
        {
            intakeMotor.setPower(INTAKE_POWER);
        }
        else
        {
            intakeMotor.setPower(0);
        }
    }

    /***
     *
     * @param on true to turn on intake, false to turn off
     */
    public void setIntakeOn(boolean on)
    {
        if (on)
        {
            intakeMotor.setPower(INTAKE_POWER);
        }
        else
        {
            intakeMotor.setPower(0);
        }
    }

    /***
     *
     * @param on true to turn on intake backward, false to turn off
     */
    public void setIntakeOnBackward(boolean on)
    {
        if (on)
        {
            intakeMotor.setPower(-INTAKE_POWER);
        }
        else
        {
            intakeMotor.setPower(0);
        }
    }

    public void toggleArm()
    {
        if (up)
        {
            arm.setPosition(ARM_DOWN);
            up = false;
        }
        else
        {
            arm.setPosition(ARM_UP);
            up = true;
        }
    }

    public void stop()
    {
        intakeMotor.setPower(0);
    }

}
