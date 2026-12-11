package org.firstinspires.ftc.teamcode.subsystems;

import static com.pedropathing.ivy.commands.Commands.instant;

import com.pedropathing.ivy.Command;

import org.firstinspires.ftc.teamcode.hardware.Hardware;
import org.firstinspires.ftc.teamcode.hardware.wrappers.MotorWrapper;

public class Transfer {
    public static final double TRANSFER_POWER = 1;
    public MotorWrapper transferMotor;

    public Transfer(Hardware hardware)
    {
        transferMotor = hardware.transferMotor;
    }

    /**
     * turns transfer on if it is off and off if it is on
     */
    public void toggleTransfer()
    {
        if (transferMotor.getPower() == 0)
        {
            transferMotor.setPower(TRANSFER_POWER);
        }
        else
        {
            transferMotor.setPower(0);
        }
    }

    /***
     *
     * @param on true to turn on transfer, false to turn off
     */
    public void setTransferOn(boolean on)
    {
        if (on)
        {
            transferMotor.setPower(TRANSFER_POWER);
        }
        else
        {
            transferMotor.setPower(0);
        }
    }

    /***
     *
     * @param on true to turn on transfer backward, false to turn off
     */
    public void setTransferOnBackward(boolean on)
    {
        if (on)
        {
            transferMotor.setPower(-TRANSFER_POWER);
        }
        else
        {
            transferMotor.setPower(0);
        }
    }

    public Command spinTransfer(boolean on)
    {
        return instant(() -> setTransferOn(on));
    }

    public void stop()
    {
        transferMotor.setPower(0);
    }

}
