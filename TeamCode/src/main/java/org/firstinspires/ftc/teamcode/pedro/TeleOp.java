package org.firstinspires.ftc.teamcode.pedro;


import com.pedropathing.drivetrain.DrivePowers;
import com.pedropathing.follower.ManualDrive;
import com.pedropathing.math.Pose;

public class TeleOp extends RobotBase {


    @Override
    public void robotInit() {
        follower = Constants.create(hardwareMap);
    }

    @Override
    public void robotInitLoop() {

    }

    @Override
    public void robotStart() {

    }

    @Override
    public void robotLoop() {

        if (false) {
            // centric
            DrivePowers powers = ManualDrive.fieldCentric(
                    -gamepad1.left_stick_y,
                    gamepad1.left_stick_x,
                    gamepad1.right_stick_x,
                    follower.pose().heading()
            );
            follower.manual(powers);
            follower.update();
        } else {
            //normal
            follower.manual(
                    -gamepad1.left_stick_y,
                    gamepad1.left_stick_x,
                    gamepad1.right_stick_x
            );
            follower.update();
        }


        telemetry.addData("Robot X", follower.pose().x());
        telemetry.addData("Robot Y", follower.pose().y());
        telemetry.addData("Robot Heading", Math.toDegrees(follower.pose().heading()));
    }

    @Override
    public void robotStop() {

    }


}
