
package org.firstinspires.ftc.teamcode.RobotSystems;

import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class LimeLightControl {

    private Limelight3A limelight3A;

    // All measurements in centimeters
    private final double CAMERA_HEIGHT_CM = 261.6;
    private final double CAMERA_ANGLE = 57.8;
    private final double GOAL_HEIGHT = 77.7;

    private double distance = -1;

    public void init(HardwareMap hardwareMap) {
        limelight3A = hardwareMap.get(Limelight3A.class, "limelight");
        limelight3A.pipelineSwitch(0);
    }

    public void start() {
        limelight3A.start();
    }

    public double getTy() {
        LLResult result = limelight3A.getLatestResult();

        if (result != null && result.isValid()) {
            return result.getTy();
        }

        return -999;
    }

    public double getDistance() {

        LLResult llResult = limelight3A.getLatestResult();

        if (llResult != null && llResult.isValid()) {

            double angleToTarget = CAMERA_ANGLE + llResult.getTy();

            double heightDifference = GOAL_HEIGHT - CAMERA_HEIGHT_CM;

            distance = heightDifference /
                    Math.tan(Math.toRadians(angleToTarget));

            return distance;

        } else {
            return -1.0;
        }
    }

    public void stop() {
        if (limelight3A != null) {
            limelight3A.stop();
        }
    }
}
