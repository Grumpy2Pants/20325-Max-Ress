package org.firstinspires.ftc.teamcode;

import static com.pedropathing.api.Paths.*;
import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.*;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.RobotSystems.LauncherControl;
import org.firstinspires.ftc.teamcode.RobotSystems.pedro.Constants;
import org.firstinspires.ftc.teamcode.mechanisms.Intake;



@Autonomous(name = "AutoPath", group = "Autonomous")
public class Auton extends LinearOpMode {

    private Follower follower;

    Intake intake = new Intake();
    private LauncherControl launcher = new LauncherControl();
    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(56, 8, 90);
    private final Pose path1 = poseFactory.of(94.7876, 10.53, -89.6923);

    private final Pose path1Control1 = poseFactory.of(53.4403, 39.5575, 0);
    private final Pose path1Control2 = poseFactory.of(94.6369, 38.5961, 0);

    private final Pose point2 = poseFactory.of(84.3902, 107.545, -89.6069);
    //launch point 2
    private final Pose point2Control1 = poseFactory.of(94.7218, 26.9633, 0);
    private final Pose point2Control2 = poseFactory.of(141.5, 113.443, 0);
    private final Pose point2Control3 = poseFactory.of(84.4503, 98.7801, 0);
    private final Pose point3 = poseFactory.of(131.3083, 94.7714, -0.5012);
    //intake
    private final Pose point3Control1 = poseFactory.of(101.821, 127.3495, 0);
    private final Pose point3Control2 = poseFactory.of(114.0729, 94.9221, 0);

    private final Pose point4 = poseFactory.of(84.2412, 32.6038, 89.6665);
    //launch point 4
    private final Pose point4Control1 = poseFactory.of(100.4479, 100.7693, 0);
    private final Pose point4Control2 = poseFactory.of(141.5, 54.1283, 0);
    private final Pose point4Control3 = poseFactory.of(113.8728, 4.6645, 0);
    private final Pose point4Control4 = poseFactory.of(84.3483, 51.0068, 0);



    // Autonomous routine


    public Command autoRoutine() {
        return sequential(
                follow(follower, path1()),
                intake.collect1(true),
                follow(follower, path2()),
                intake.collect1(false),
                launcher.beginLauncher1(),

                follow(follower, path3()),
                intake.collect1(true),
                follow(follower, path4()),
                intake.collect1(false),
                launcher.beginLauncher1()
        );
    }

    @Override
    public void runOpMode() {
        Scheduler.reset();
        follower = Constants.create(hardwareMap);
        intake.init(hardwareMap);
        launcher.init(hardwareMap);
        follower.setPose(start);
        follower.update();

        waitForStart();
        schedule(autoRoutine());
        while (opModeIsActive()) {
            follower.update();
            Scheduler.execute();

            telemetry.addData("x", follower.pose().x());
            telemetry.addData("y", follower.pose().y());
            telemetry.addData("heading", follower.pose().heading());

            if (follower.currentPath() != null) {
                telemetry.addData("Current path distance remaining", follower.distanceToEndpoint());
                telemetry.addData("Path number", follower.pathIndex());
            }

            telemetry.update();
        }
    }

    public Path path1() {
        return Paths.curve(start, path1Control1, path1Control2, path1).tangent();
    }

    public Path path2() {
        return Paths.curve(path1, point2Control1, point2Control2, point2Control3, point2).reverseTangent();
    }

    public Path path3() {
        return Paths.curve(point2, point3Control1, point3Control2, point3).tangent();
    }

    public Path path4() {
        return Paths.curve(point3, point4Control1, point4Control2, point4Control3, point4Control4, point4).reverseTangent();
    }
}
