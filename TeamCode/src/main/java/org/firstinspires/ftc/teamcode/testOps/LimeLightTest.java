
package org.firstinspires.ftc.teamcode.testOps;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;


import org.firstinspires.ftc.teamcode.RobotSystems.LimeLightControl;

@TeleOp
@Disabled
public class LimeLightTest extends OpMode {


    private LimeLightControl limeLightControl;

    @Override
    public void init() {
        limeLightControl = new LimeLightControl();
        limeLightControl.init(hardwareMap);
    }

    @Override
    public void start() {
        limeLightControl.start();
    }

    @Override
    public void loop() {
        telemetry.addData("Distance (cm)", limeLightControl.getDistance());
        telemetry.addData("Raw TY", limeLightControl.getTy());
        telemetry.update();
    }
}
