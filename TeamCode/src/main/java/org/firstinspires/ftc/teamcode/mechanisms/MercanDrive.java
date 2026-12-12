
package org.firstinspires.ftc.teamcode.mechanisms;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class MercanDrive {

    private DcMotor BLMotor, BRMotor, FLMotor, FRMotor;

    public void init(HardwareMap hwMap) {

        // Motor Assignment
        FLMotor = hwMap.get(DcMotor.class, "FL");
        BLMotor = hwMap.get(DcMotor.class, "BL");
        FRMotor = hwMap.get(DcMotor.class, "FR");
        BRMotor = hwMap.get(DcMotor.class, "BR");

        FLMotor.setDirection(DcMotor.Direction.REVERSE);
        BLMotor.setDirection(DcMotor.Direction.REVERSE);

        FLMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        FRMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        BLMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        BRMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
    }

    // Robot Oriented Mecanum Drive
    public void drive(double forward, double strafe, double rotate) {

        double frontLeftPower = forward + strafe + rotate;
        double backLeftPower = forward - strafe + rotate;
        double frontRightPower = forward - strafe - rotate;
        double backRightPower = forward + strafe - rotate;

        double maxPower = Math.max(1.0,
                Math.max(
                        Math.max(Math.abs(frontLeftPower), Math.abs(backLeftPower)),
                        Math.max(Math.abs(frontRightPower), Math.abs(backRightPower))
                )
        );

        FLMotor.setPower(frontLeftPower / maxPower);
        BLMotor.setPower(backLeftPower / maxPower);
        FRMotor.setPower(frontRightPower / maxPower);
        BRMotor.setPower(backRightPower / maxPower);
    }
}
