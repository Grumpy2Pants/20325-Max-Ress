package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.RobotSystems.LimeLightControl;
import org.firstinspires.ftc.teamcode.mechanisms.MercanDrive;
@TeleOp
public class FOTeleOp extends OpMode {
    private LimeLightControl limeLightControl;
    MercanDrive drive = new MercanDrive();
    double forward, strafe, rotate;

    @Override
    public void init() {
        drive.init(hardwareMap);
        limeLightControl = new LimeLightControl();
        limeLightControl.init(hardwareMap);
        limeLightControl.start();

    }

    @Override
    public void loop() {
        forward = gamepad1.left_stick_y;
        strafe = -gamepad1.left_stick_x;
        rotate = -gamepad1.right_stick_x;
        telemetry.addData("Distance", limeLightControl.getDistance());
        drive.driveFieldRelative(forward,strafe,rotate);
        
    }
}
