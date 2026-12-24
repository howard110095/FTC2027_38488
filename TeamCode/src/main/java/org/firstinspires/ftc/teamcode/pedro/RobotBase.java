package org.firstinspires.ftc.teamcode.pedro;

import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;

import com.pedropathing.follower.Follower;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import org.firstinspires.ftc.teamcode.pedro.Constants;

import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.hardwareMap;


public abstract class RobotBase extends OpMode {
    public static Follower follower;


    public void init() {
        follower = Constants.create(hardwareMap);

        //follower
//        follower = Constants.createFollower(hardwareMap);
//        telemetryM = PanelsTelemetry.INSTANCE.getTelemetry();

        robotInit();
//        follower.setStartingPose(startingPose == null ? new Pose() : startingPose);
        follower.update();

        //setting
//        colorSpinner = new ColorSpinner(hardwareMap, telemetry);
//        intake = new Intake(hardwareMap, telemetry);
//        shooter = new Shooter(hardwareMap, telemetry);
//        foot = new Foot(hardwareMap, telemetry);

        //april tag
//        AprilTagNumber = 0;
//
//        telemetry.addData("init", "done");
//        telemetry.update();
    }

    public void init_loop() {
        robotInitLoop();
//        telemetry.addData("Status", "Waiting for start...");
//        telemetry.update();
    }

    public void start() {
//        shooter.limelight.start();
        robotStart();
    }

    public void loop() {
        robotLoop();
//        savedPose = follower.getPose();
    }

    public void stop() {
        robotStop();
//        shooter.limelight.stop();
    }








    protected abstract void robotInit();

    protected abstract void robotInitLoop();

    protected abstract void robotStart();

    protected abstract void robotLoop();

    protected abstract void robotStop();

}
