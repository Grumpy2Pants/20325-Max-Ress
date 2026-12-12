package org.firstinspires.ftc.teamcode.RobotSystems;

import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.hardware.HardwareMap;
public class LauncherControl {
    private LimeLightControl limeLight;
    private Servo servoPos;

    private Servo armServo1;
    private DcMotorEx motor;

    public  double yellowAdjustment = 0;

    public double colorAdjustment = 0;

    private static final double TICKS_PER_REV = 28.0;

    public void launch(){

    }


    public void manualLaunchYellow(){

    }

    public void manualLaunchColor(){

    }

    public void beginLauncher(){
        motor.setVelocity((6000 - yellowAdjustment) * TICKS_PER_REV / 60.0);
    }

    public void updateLauncher(){ // needs to be automated to change for each ball and adjust servo automatically
        motor.setVelocity((getRPM(limeLight.getDistance())) * TICKS_PER_REV / 60.0);
    }




    public void Stop(){
        motor.setPower(0);
    }




    public void init(HardwareMap hardwareMap){
        //Servo name put into control hub config
        String servoName = "launchServo";
        String motorName = "launchMotor";
        String armServo = "armServo";
        servoPos = hardwareMap.get(Servo.class, servoName);
        armServo1 = hardwareMap.get(Servo.class, armServo);
        motor = hardwareMap.get(DcMotorEx.class, motorName);
        motor.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);

    }

    public void setServoPos(double angle){
        servoPos.setPosition(angle);
    }

    public void setArmServoPos(double angle){armServo1.setPosition(angle);};

    //Returns RPM
    private double getRPM(double d){
        double velocity = Math.sqrt(
                (981.0 * Math.pow(d, 2)) /
                (2.0 * Math.pow(Math.cos(Math.toRadians(60)), 2) *
                (d * Math.tan(Math.toRadians(60)) - 117.0))
        );
        velocity = velocity/100; //CM to M
        return (60 * velocity) / (Math.PI * 0.096); // velocity to RPM
    }

}
