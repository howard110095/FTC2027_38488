package org.firstinspires.ftc.teamcode.pedro;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
@TeleOp(name = "TeleBlue", group = "Examples")
public class TeleBlue  extends Tele {
    @Override
    protected int targetAprilTag() {
        return 2;
    }
}
