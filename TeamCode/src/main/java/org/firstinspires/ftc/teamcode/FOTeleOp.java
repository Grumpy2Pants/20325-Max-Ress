package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.RobotSystems.LauncherControl;
import org.firstinspires.ftc.teamcode.RobotSystems.LimeLightControl;
import org.firstinspires.ftc.teamcode.mechanisms.Intake;
import org.firstinspires.ftc.teamcode.mechanisms.MercanDrive;
@TeleOp
public class FOTeleOp extends OpMode {
    private LimeLightControl limeLightControl;
    MercanDrive drive = new MercanDrive();
    LauncherControl launcherControl = new LauncherControl();
    double forward, strafe, rotate;

    @Override
    public void init() {
        drive.init(hardwareMap);
        limeLightControl = new LimeLightControl();
        limeLightControl.init(hardwareMap);
        limeLightControl.start();
        launcherControl.init(hardwareMap);

    }

    @Override
    public void loop() {
      //GamePad 1 Controls
        forward = gamepad1.left_stick_y;
        strafe = -gamepad1.left_stick_x;
        rotate = -gamepad1.right_stick_x;
        drive.driveFieldRelative(forward,strafe,rotate);


        //GamePad 2 Controls
        if (gamepad2.left_bumper){
            launcherControl.beginLauncher();
        }
        if (gamepad2.right_bumper){
            launcherControl.Stop();
        }
        if(gamepad2.a){ //Automated Launching
            launcherControl.updateLauncher();
        }

        //Manual Launching
        if(gamepad2.x){
            launcherControl.setServoPos(0.35);
        }
        if(gamepad2.b){
            launcherControl.setServoPos(0.48);
        }

        if(gamepad2.right_trigger_pressed){
           launcherControl.manualLaunchYellow();
        }

        if(gamepad2.leftTriggerWasPressed()){
            launcherControl.manualLaunchColor();
        }

        //Accuracy Adjustment
        if(gamepad2.dpad_up){
            launcherControl.colorAdjustment ++;
        }

        if(gamepad2.dpad_down){
            launcherControl.colorAdjustment --;
        }

        if (gamepad2.dpad_left){
            launcherControl.yellowAdjustment --;
        }

        if(gamepad2.dpad_right) {
            launcherControl.yellowAdjustment ++;
        }


    }
}
