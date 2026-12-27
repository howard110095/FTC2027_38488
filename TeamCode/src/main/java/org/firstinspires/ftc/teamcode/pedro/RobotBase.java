package org.firstinspires.ftc.teamcode.pedro;

import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;

import com.pedropathing.follower.Follower;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.pedro.Constants;

import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.hardwareMap;


import com.qualcomm.robotcore.hardware.AnalogInput;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.ColorSensor;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.LLResultTypes;

public abstract class RobotBase extends OpMode {
    public static Follower follower;
    public Limelight3A limelight;
    public DcMotorEx shooterL, shooterR, intakeL, intakeR;
    public CRServo turretL, turretR;
    public Servo pitchL, pitchR, breakL, breakR, blocker, lift;
    public AnalogInput aimAnalogInput;


    public void init() {
        follower = Constants.create(hardwareMap);

        // DEVICE NAME
        limelight = hardwareMap.get(Limelight3A.class, "limelight");
        shooterL = hardwareMap.get(DcMotorEx.class, "shooterL");
        shooterR = hardwareMap.get(DcMotorEx.class, "shooterR");
        intakeL = hardwareMap.get(DcMotorEx.class, "intakeL");
        intakeR = hardwareMap.get(DcMotorEx.class, "intakeR");
        turretL = hardwareMap.get(CRServo.class, "turretL");
        turretR = hardwareMap.get(CRServo.class, "turretR");
        aimAnalogInput = hardwareMap.get(AnalogInput.class, "aimAnalogInput");
        pitchL = hardwareMap.get(Servo.class, "pitchL");
        pitchR = hardwareMap.get(Servo.class, "pitchR");
        breakL = hardwareMap.get(Servo.class, "breakL");
        breakR = hardwareMap.get(Servo.class, "breakR");
        blocker = hardwareMap.get(Servo.class, "blocker");
        lift = hardwareMap.get(Servo.class, "lift");
//        led = hardwareMap.get(Servo.class, "LED");
//        led.setPosition(1);
//        led1 = hardwareMap.get(Servo.class, "LED1");
//        led1.setPosition(1);
//        led2 = hardwareMap.get(Servo.class, "LED2");
//        led2.setPosition(1);

        shooterL.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);
        shooterL.setMode(DcMotorEx.RunMode.RUN_WITHOUT_ENCODER);
        shooterL.setPower(0);
        shooterR.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);
        shooterR.setMode(DcMotorEx.RunMode.RUN_WITHOUT_ENCODER);
        shooterR.setPower(0);
        intakeL.setMode(DcMotorEx.RunMode.RUN_WITHOUT_ENCODER);
        intakeL.setPower(0);
        intakeR.setMode(DcMotorEx.RunMode.RUN_WITHOUT_ENCODER);
        intakeR.setPower(0);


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
        telemetry.addData("Status", "Waiting for start...");
        telemetry.update();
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


    public void renewPosition(int apriltagNumber){

    }
}
