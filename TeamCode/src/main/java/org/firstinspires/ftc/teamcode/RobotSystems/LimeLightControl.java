package org.firstinspires.ftc.teamcode.RobotSystems;

import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
// ALl code managed here is in centimeters
public class LimeLightControl extends OpMode {

    private Limelight3A limelight3A;
    private double CAMERA_HEIGHT_CM;
    private double CAMERA_ANGLE;
    private double GOAL_HEIGHT = 151.257;
    private double distance = 0;



    @Override
    public void init() {
        limelight3A = hardwareMap.get(Limelight3A.class,"limelight");
        limelight3A.pipelineSwitch(0);
    }

    @Override
    public void loop() {

        telemetry.addData("Distance", getDistance());
    }

    public void start(){
        limelight3A.start();
    }

    public double getDistance(){
        LLResult llResult = limelight3A.getLatestResult();


        if(llResult != null && llResult.isValid()){
            double angleToTarget = CAMERA_ANGLE + llResult.getTy();
            double heightDifference = GOAL_HEIGHT - CAMERA_HEIGHT_CM;
            distance = heightDifference / Math.tan(Math.toRadians(angleToTarget));
            return distance;
        }else{
            telemetry.addData("No Valid Target", " found");
            return -1.0;
        }



    }
}
