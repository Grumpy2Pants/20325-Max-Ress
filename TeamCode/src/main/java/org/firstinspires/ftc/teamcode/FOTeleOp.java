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
    Intake intake = new Intake();
    double forward, strafe, rotate;

    @Override
    public void init() {
        drive.init(hardwareMap);
        limeLightControl = new LimeLightControl();
        limeLightControl.init(hardwareMap);
        limeLightControl.start();
        launcherControl.init(hardwareMap);
        intake.init(hardwareMap);
    }

    @Override
    public void loop() {
      //GamePad 1 Controls
        forward = gamepad1.left_stick_y;
        strafe = -gamepad1.left_stick_x;
        rotate = -gamepad1.right_stick_x;
        drive.driveFieldRelative(forward,strafe,rotate);
        intake.collect(gamepad1.right_bumper);



        //GamePad 2 Controls
        if(gamepad2.a){launcherControl.beginLauncher();}
        if(gamepad2.right_bumper){launcherControl.yellowAdjustment += 100;}
        if(gamepad2.left_bumper){launcherControl.yellowAdjustment -=100;}
        if(gamepad2.x){launcherControl.setServoPos(0.27);} //yellow
        if(gamepad2.b){launcherControl.setServoPos(.48);} // colored
        double servoPosition = (gamepad1.left_stick_y + 1.0) / 2.0;
        if(Math.abs(gamepad2.left_stick_y) > 0.05){
            launcherControl.setArmServoPos(servoPosition);}
        if(gamepad2.y){launcherControl.Stop();}


    }
}
