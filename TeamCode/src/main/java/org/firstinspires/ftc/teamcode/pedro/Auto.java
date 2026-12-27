package org.firstinspires.ftc.teamcode.pedro;

import static org.firstinspires.ftc.teamcode.pedro.RobotConstants.*;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import com.pedropathing.paths.Path;

import static com.pedropathing.api.Paths.line;
import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;


public abstract class Auto extends RobotBase {
    protected abstract int targetAprilTag();

    private final PoseFactory poseFactory = PoseFactory.degrees();

    // Poses
//    protected final Pose startPose = poseFactory.of(24, 24, 0);
//    protected final Pose scorePose = poseFactory.of(48, 48, 90);
//    protected final Pose parkPose = poseFactory.of(72, 48, 90);

    // Path methods
    private Path startToScore() {
        return line(startPose, scorePose).linear(startPose, scorePose);
    }

    private Path park() {
        return line(scorePose, parkPose).linear(scorePose, parkPose);
    }

    private Command autoRoutine() {
        return sequential(
                follow(follower, startToScore()),
                // Add mechanism commands here.
                follow(follower, park())
        );
    }

    @Override
    public void robotInit() {
        Scheduler.reset();

        follower = Constants.create(hardwareMap);
        follower.setPose(startPose);
        follower.update();
    }

    @Override
    public void robotInitLoop() {

    }

    @Override
    public void robotStart() {
        schedule(autoRoutine());
    }

    @Override
    public void robotLoop() {
        follower.update();
        Scheduler.execute();
        // add your other methods needed in the loop here


        telemetry.addData("Follower Mode", follower.mode());
        telemetry.update();
    }


    @Override
    public void robotStop() {
        OpModeStorage.autonomousEndPose = follower.pose();
    }
}