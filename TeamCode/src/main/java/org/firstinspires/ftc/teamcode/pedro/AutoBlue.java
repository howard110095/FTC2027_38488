package org.firstinspires.ftc.teamcode.pedro;

import static org.firstinspires.ftc.robotcore.external.hardware.camera.controls.ExposureControl.Mode.Auto;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;


@Autonomous(name = "AutoBlue", group = "Examples")
public class AutoBlue extends Auto {
    @Override
    protected int targetAprilTag() {
        return 2;
    }
}
