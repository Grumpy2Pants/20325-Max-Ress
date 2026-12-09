package org.firstinspires.ftc.teamcode;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.hardware.HardwareMap;
import org.firstinspires.ftc.teamcode.RobotSystems.LauncherControl;

@Autonomous
public class AutonomousComp extends OpMode {

    private LauncherControl Launcher;


    @Override
    public void init(){
        Launcher.init(hardwareMap);
    }

    @Override
    public void loop(){

    }

    @Override
    public void start(){
        Launcher.beginLauncher();
    }

}
