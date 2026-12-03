package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

/*
 * Park autonomous that drives forward, strafes LEFT, then reverses back.
 * The routine and its timings live in BioBuzzAutoPark.
 */
@Autonomous(name = "BioBuzz Auto Park Left", group = "StarterBot")
public class BioBuzzAutoParkLeft extends BioBuzzAutoPark {
    @Override
    protected double strafeDirection() {
        return -1; // left
    }
}
