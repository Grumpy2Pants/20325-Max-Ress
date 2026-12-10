package org.firstinspires.ftc.teamcode.pedro;
import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.hardwareMap;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.HardwareMap;
import org.firstinspires.ftc.teamcode.RobotSystems.LauncherControl;
@Autonomous
public class AutonomousComp extends OpMode {

    private LauncherControl Launcher;
private Follower follower;
    private final PoseFactory p = PoseFactory.degrees();
    private final Pose startPose = p.of(24, 24, 0);
    private final Pose park = p.of(48, 48, 90);

    @Override
    public void init(){
        Launcher.init(hardwareMap);
        follower = Constants.create(hardwareMap);
        follower.setPose(startPose);
    }

    @Override
    public void loop(){
        Launcher.updateLauncher();
    }

    @Override
    public void start(){
        Launcher.beginLauncher();
    }

}
