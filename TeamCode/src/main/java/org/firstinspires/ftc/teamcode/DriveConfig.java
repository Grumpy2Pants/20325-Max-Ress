package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.mechanisms.DriveCode;
import org.firstinspires.ftc.teamcode.mechanisms.TestBot1;

@TeleOp
public class DriveConfig extends OpMode {
    TestBot1 blWheel = new TestBot1("BL");
    TestBot1 tlWheel = new TestBot1("FL");
    TestBot1 brWheel = new TestBot1("BR");
    TestBot1 trWheel = new TestBot1("FR");

    private double speed;
    private double maxSpeed;

    private boolean mode;
    DriveCode drive = new DriveCode();
    double forward, strafe, rotate;


    public DriveConfig() {
        speed = 0.15;
        maxSpeed = 0.25;
        mode = false;

    }

    @Override
    public void init() {
        blWheel.init(hardwareMap);
        tlWheel.init(hardwareMap);
        brWheel.init(hardwareMap);
        trWheel.init(hardwareMap);

        drive.init(hardwareMap);
    }

    @Override
    public void loop() {
        if(gamepad1.right_bumper){
            maxSpeed = 0.05;
        } else if (gamepad1.left_bumper){
            maxSpeed = 0.50;
        } else{
            maxSpeed = 0.25;
        }


            forward = gamepad1.left_stick_y * -1;
            strafe = gamepad1.left_stick_x ;
            rotate = gamepad1.right_stick_x;

        drive.driveFieldReletive(forward,strafe,rotate, maxSpeed);


    }
}
