package org.firstinspires.ftc.teamcode.testOps;


import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.RobotSystems.LauncherControl;

@TeleOp
@Disabled
public class LauncherTest extends OpMode {

    LauncherControl launcherControl = new LauncherControl();


    @Override
    public void init() {
        launcherControl.init(hardwareMap);

    }

    @Override
    public void loop(){
        if(gamepad1.left_bumper){
            launcherControl.beginLauncher();

        }if (gamepad1.right_bumper){
            launcherControl.Stop();
        }

        if (gamepad1.a){
            launcherControl.setServoPos(0.35);
        }
        if(gamepad1.b){
            launcherControl.setServoPos(.48);
        }





    }
}
