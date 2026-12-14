package org.firstinspires.ftc.teamcode.subsystems;

import org.firstinspires.ftc.teamcode.hardware.Hardware;
import org.firstinspires.ftc.teamcode.hardware.wrappers.CRServoWrapper;
import org.firstinspires.ftc.teamcode.hardware.wrappers.MotorWrapper;
import org.firstinspires.ftc.teamcode.hardware.wrappers.ServoWrapper;

public class Turret {
    public static final double STOP_POSITION = 0.5;
    public static final double SPEED = 0.1;
//    public static final double SERVO_POWER = 0.1;
    public static final double SERVO_STEP = 0.007;
    public double servoPosition;
    public ServoWrapper servo1;
    public ServoWrapper servo2;

    public Turret(Hardware hardware)
    {
        servo1 = hardware.turretServo1;
//        servo2 = hardware.turretServo2;
        servoPosition = 0.5;
        servo1.setPosition(servoPosition);
//        servo2.setPosition(servoPosition);
    }
    public void moveLeft()
    {
        if (servoPosition < 1)
        {
            servoPosition += SERVO_STEP;
            servo1.setPosition(servoPosition);
        }
//        servo2.setPosition(servoPosition);
    }

    public void moveRight()
    {
        if (servoPosition > 0)
        {
            servoPosition -= SERVO_STEP;
            servo1.setPosition(servoPosition);
        }
//        servo2.setPosition(servoPosition);
    }

//    public void stop()
//    {
//        servo1.setPower(0);
//        servo2.setPower(0);
//    }

    public void setAngle(double angle)
    {
        //for non-continuous servo
//        angle /= (2 * Math.PI);
//        servo1.setPosition(angle);
//        servo2.setPosition(angle);
    }
}
