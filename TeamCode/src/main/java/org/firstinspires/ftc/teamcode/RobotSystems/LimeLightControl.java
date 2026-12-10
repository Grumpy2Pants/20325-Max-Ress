package org.firstinspires.ftc.teamcode.RobotSystems;

import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.hardware.HardwareMap;
// ALl code managed here is in centimeters
public class LimeLightControl{

    private Limelight3A limelight3A;
    private double CAMERA_HEIGHT_CM = 3;
    private double CAMERA_ANGLE = 90;
    private double GOAL_HEIGHT = 151.257;
    private double distance = 0;

    private HardwareMap hardwareMap;




    public void init() {

        limelight3A = hardwareMap.get(Limelight3A.class,"limelight");
        limelight3A.pipelineSwitch(0);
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

            return -1.0;
        }



    }
}
