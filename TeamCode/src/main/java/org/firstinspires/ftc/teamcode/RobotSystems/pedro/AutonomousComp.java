
package org.firstinspires.ftc.teamcode.RobotSystems.pedro;

import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.api.PoseFactory;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.RobotSystems.LauncherControl;

@Autonomous(name = "AutonomousComp")
public class AutonomousComp extends OpMode {

    private LauncherControl launcher;
    private Follower follower;

    private final PoseFactory p = PoseFactory.degrees();

    private final Pose startPose = p.of(24, 24, 0);
    private final Pose parkPose = p.of(48, 48, 90);

    @Override
    public void init() {

        launcher = new LauncherControl();
        launcher.init(hardwareMap);

        follower = Constants.create(hardwareMap);
        follower.setPose(startPose);
    }

    @Override
    public void start() {
        launcher.beginLauncher();
    }

    @Override
    public void loop() {

        follower.update();

        //launcher.updateLauncher();
    }
}
