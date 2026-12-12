package org.firstinspires.ftc.teamcode.RobotSystems;

import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.Servo;
import com.pedropathing.ivy.Command;
import static com.pedropathing.ivy.commands.Commands.instant;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.pedropathing.ivy.Command;
import static com.pedropathing.ivy.commands.Commands.*;
import static com.pedropathing.ivy.groups.Groups.*;
public class LauncherControl {
   // private LimeLightControl limeLight;
    private Servo servoPos;

    public Servo armServo1;
    private DcMotorEx motor;

    public  double yellowAdjustment = -3600;

    public double colorAdjustment = 0;

    private static final double TICKS_PER_REV = 28.0;

    private String[] loadedColors = new String[3];


    public void launch(){

    }


    public void manualLaunchYellow(){

    }

    public void manualLaunchColor(){

    }

    public void beginLauncher(){
        motor.setVelocity((6000 + yellowAdjustment) * TICKS_PER_REV / 60.0);
    }
    public Command beginLauncher1() {
        return sequential(

                // Spin up launcher
                instant(() -> {
                    motor.setVelocity(
                            (6000 + yellowAdjustment) * TICKS_PER_REV / 60.0
                    );
                }),

                // Set launch angle
                instant(() -> {
                    servoPos.setPosition(0.5);
                }),

                // Release ball
                instant(() -> {
                    armServo1.setPosition(1.0);
                }),

                // Allow servo to release
                waitMs(500),

                // Reset launch servo
                instant(() -> {
                    armServo1.setPosition(0.0);
                }),

                // Stop launcher
                instant(() -> {
                    motor.setPower(0);
                })
        );
    }


   /* public void updateLauncher() {
        double distance = limeLight.getDistance();

        if (distance <= 0) {
            return;
        }

        double targetRPM = getRPMYellow(distance);

        if (targetRPM > 0) {
            motor.setVelocity(targetRPM * TICKS_PER_REV / 60.0);
        }
    }
        */




    public void Stop(){
        motor.setPower(0);
    }




    public void init(HardwareMap hardwareMap){
        //Servo name put into control hub config
        String servoName = "launchServo";
        String motorName = "launchMotor";
        String armServo = "armServo";
        servoPos = hardwareMap.get(Servo.class, armServo);
        armServo1 = hardwareMap.get(Servo.class, servoName);
        motor = hardwareMap.get(DcMotorEx.class, motorName);
        motor.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);

    }

    public void setServoPos(double angle){
        servoPos.setPosition(angle);
    }

    public void setArmServoPos(double angle){armServo1.setPosition(angle);};

    //Returns RPM

    private double getRPMYellow(double distanceCM) {

        double angle = Math.toRadians(60);

        // Heights in centimeters
        double launchHeight = 35.56;  // 14 inches
        double targetHeight = 149.86; // 59 inches

        double heightDifference = targetHeight - launchHeight;

        double denominator = 2.0 * Math.pow(Math.cos(angle), 2)
                * (distanceCM * Math.tan(angle) - heightDifference);

        if (distanceCM <= 0 || denominator <= 0) {
            return -1;
        }

        // Required ball velocity in cm/s
        double velocity = Math.sqrt(
                (981.0 * Math.pow(distanceCM, 2)) / denominator
        );

        // Convert cm/s to m/s
        velocity /= 100.0;

        // Convert to wheel RPM (96mm diameter)
        return (60.0 * velocity) / (Math.PI * 0.096);
    }

    private double getRPMColor(double distanceCM) {

        double angle = Math.toRadians(60);

        // Heights in centimeters
        double launchHeight = 35.56;
        double targetHeight = 149.86;

        double heightDifference = targetHeight - launchHeight;

        if (distanceCM <= 0) {
            return -1;
        }

        double denominator = 2.0 * Math.pow(Math.cos(angle), 2)
                * (distanceCM * Math.tan(angle) - heightDifference);

        if (denominator <= 0) {
            return -1;
        }

        // Required ball velocity in cm/s
        double velocity = Math.sqrt(
                (981.0 * Math.pow(distanceCM, 2)) / denominator
        );

        // Convert to inches/s
        double velocityInches = velocity / 2.54;

        // Colored ball experimental calibration
        double velocitySlope = 0.0234122;
        double velocityIntercept = 156.45;

        double targetRPM =
                (velocityInches - velocityIntercept) / velocitySlope;

        // Limit to tested RPM range
        if (targetRPM < 3000 || targetRPM > 6000) {
            return -1;
        }

        return targetRPM;
    }


}
