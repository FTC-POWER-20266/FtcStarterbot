package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

/*
 * Park autonomous that drives forward, strafes RIGHT, then reverses back.
 * The routine and its timings live in BioBuzzAutoPark.
 */
@Autonomous(name = "BioBuzz Auto Park Right", group = "StarterBot")
public class BioBuzzAutoParkRight extends BioBuzzAutoPark {
    @Override
    protected double strafeDirection() {
        return 1; // right
    }
}
