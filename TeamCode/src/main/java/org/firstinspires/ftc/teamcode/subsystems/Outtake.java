package org.firstinspires.ftc.teamcode.subsystems;

import static com.pedropathing.ivy.commands.Commands.instant;

import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;

import org.firstinspires.ftc.teamcode.hardware.Hardware;
import org.firstinspires.ftc.teamcode.hardware.wrappers.MotorWrapper;

public class Outtake {
    public static final double OUTTAKE_POWER = 0.775;
    public MotorWrapper outtakeMotor;
    public DcMotorEx outtakeMoterEx;

    public Outtake(Hardware hardware)
    {

        outtakeMotor = hardware.outtakeMotor;
        outtakeMoterEx = (DcMotorEx) outtakeMotor.motor;
    }

    public void toggleOuttake()
    {
        if (outtakeMotor.getPower() == 0)
        {
            outtakeMotor.setPower(OUTTAKE_POWER);
        }
        else
        {
            outtakeMotor.setPower(0);
        }
    }
    /***
     *
     * @param on true to turn on outtake, false to turn off
     */
    public void setOuttakeOn(boolean on)
    {
        if (on)
        {
            outtakeMotor.setPower(OUTTAKE_POWER);
        }
        else
        {
            outtakeMotor.setPower(0);
        }
    }

    public void setOuttakePow(double power)
    {
        outtakeMotor.setPower(power);
    }

    public Command setOuttakePower(double power)
    {
        return instant(() -> setOuttakePow(power));
    }

    public Command spinOuttake(boolean on)
    {
        return instant(() -> setOuttakeOn(on));
    }

    public void stop()
    {
        outtakeMotor.setPower(0);
    }

}
