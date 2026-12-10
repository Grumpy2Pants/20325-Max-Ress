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

import org.firstinspires.ftc.teamcode.pedro.Constants;

@Autonomous(name = "AutoPath", group = "Autonomous")
public class Auton extends LinearOpMode {

    private Follower follower;

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(56, 8, 90);
    private final Pose path1 = poseFactory.of(93.9553, 12.0282, -86.2615);
    private final Pose path1Control1 = poseFactory.of(53.4403, 39.5575, 0);
    private final Pose path1Control2 = poseFactory.of(92.3063, 37.2643, 0);
    private final Pose point2 = poseFactory.of(74.1653, 114.2647, -159.7324);
    private final Pose point2Control1 = poseFactory.of(97.1141, 26.69, 0);
    private final Pose point2Control2 = poseFactory.of(90.947, 76.6781, 0);
    private final Pose point2Control3 = poseFactory.of(64.2986, 29.7689, 0);
    private final Pose point2Control4 = poseFactory.of(36.8807, 100.4967, 0);
    private final Pose point3 = poseFactory.of(85.1608, 102.2657, -90.8301);
    private final Pose point3Control1 = poseFactory.of(85.371, 116.7753, 0);
    private final Pose point4 = poseFactory.of(11.1808, 47.1704, -179.3411);
    private final Pose point4Control1 = poseFactory.of(58.0211, 129.0596, 0);
    private final Pose point4Control2 = poseFactory.of(15.009, 131.5333, 0);
    private final Pose point4Control3 = poseFactory.of(38.7938, 47.488, 0);
    private final Pose point5 = poseFactory.of(85.4759, 20.6823, 89.6342);
    private final Pose point5Control1 = poseFactory.of(44.0404, 51.0455, 0);
    private final Pose point5Control2 = poseFactory.of(25.0042, 0, 0);
    private final Pose point5Control3 = poseFactory.of(85.7773, 67.8796, 0);

    // Autonomous routine
    public Command autoRoutine() {
        return sequential(
                follow(follower, path1()),
                follow(follower, path2()),
                follow(follower, path3()),
                follow(follower, path4()),
                follow(follower, path5())
        );
    }

    @Override
    public void runOpMode() {
        Scheduler.reset();
        follower = Constants.create(hardwareMap);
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
        return Paths.curve(path1, point2Control1, point2Control2, point2Control3, point2Control4, point2).reverseTangent();
    }

    public Path path3() {
        return Paths.curve(point2, point3Control1, point3).tangent();
    }

    public Path path4() {
        return Paths.curve(point3, point4Control1, point4Control2, point4Control3, point4).tangent();
    }

    public Path path5() {
        return Paths.curve(point4, point5Control1, point5Control2, point5Control3, point5).reverseTangent();
    }
}
