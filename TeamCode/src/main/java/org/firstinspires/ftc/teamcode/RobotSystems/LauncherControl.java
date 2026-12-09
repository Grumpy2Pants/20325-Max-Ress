package org.firstinspires.ftc.teamcode.RobotSystems;

import com.qualcomm.robotcore.hardware.Servo;
public class LauncherControl {
    private LimeLight limeLight;
    private Servo servo;

    public void LaunchBall(){

    }

    //Returns RPM
    private double getRPM(double d){
        double velocity = Math.sqrt(
                (981.0 * Math.pow(d, 2)) /
                (2.0 * Math.pow(Math.cos(Math.toRadians(60)), 2) *
                (d * Math.tan(Math.toRadians(60)) - 117.0))
        );
        velocity = velocity/100; //CM to M
        return (60 * velocity) / (Math.PI * 0.096); // velocity to mm
    }

}
