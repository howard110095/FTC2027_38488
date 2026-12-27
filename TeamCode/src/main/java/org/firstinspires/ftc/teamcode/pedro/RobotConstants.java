package org.firstinspires.ftc.teamcode.pedro;


import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;

public class RobotConstants {
    private static final PoseFactory poseFactory = PoseFactory.degrees();
    // Poses
    public static final Pose startPose = poseFactory.of(24, 24, 0);
    protected static final Pose scorePose = poseFactory.of(48, 48, 90);
    protected static final Pose parkPose = poseFactory.of(72, 48, 90);
}
