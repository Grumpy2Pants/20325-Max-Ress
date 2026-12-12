package org.firstinspires.ftc.teamcode.testOps;


import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.RobotSystems.LauncherControl;
import org.firstinspires.ftc.teamcode.mechanisms.Intake;
import org.firstinspires.ftc.teamcode.mechanisms.colorSensor;

@TeleOp
@Disabled

public class LauncherTest extends OpMode {

    LauncherControl launcherControl = new LauncherControl();
    Intake intake = new Intake();

    colorSensor colorSensor = new colorSensor();

    @Override
    public void init() {
        launcherControl.init(hardwareMap);
        intake.init(hardwareMap);
        colorSensor.init(hardwareMap);
    }

    @Override

    public void loop(){

        colorSensor.getDetectedColor(telemetry);
        telemetry.addData("Yellow Adjustment", launcherControl.yellowAdjustment);

        if(gamepad1.left_bumper){
            launcherControl.beginLauncher();
        }

        intake.collect(gamepad1.right_bumper);

        // Servo positioning
        if(gamepad1.a){
            launcherControl.setServoPos(0.27); //Og .35
        }

        if(gamepad1.b){
            launcherControl.setServoPos(0.48);
        }

        // Manual servo control using left joystick
        double servoPosition = (gamepad1.left_stick_y + 1.0) / 2.0;

        if(Math.abs(gamepad1.left_stick_y) > 0.05){
            launcherControl.setArmServoPos(servoPosition);
        }

        if(launcherControl.yellowAdjustment <= 5900){if(gamepad1.xWasReleased()){
            launcherControl.yellowAdjustment += 100;
        }}

        if(gamepad1.yWasReleased()){
            launcherControl.yellowAdjustment -= 100;
        }
    }
}
