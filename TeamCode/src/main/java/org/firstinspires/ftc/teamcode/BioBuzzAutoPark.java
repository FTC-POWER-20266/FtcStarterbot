package org.firstinspires.ftc.teamcode;

import static com.qualcomm.robotcore.hardware.DcMotor.ZeroPowerBehavior.BRAKE;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.util.ElapsedTime;

/*
 * A simple "park" autonomous: drive forward, strafe sideways, then reverse back.
 *
 * This file holds the shared routine. It does NOT show up on the Driver Station by itself
 * (it's "abstract"). Instead, two small files use it:
 *   - BioBuzzAutoParkLeft  -> strafes to the LEFT
 *   - BioBuzzAutoParkRight -> strafes to the RIGHT
 * Change the timings below once and both versions get the change.
 *
 * Like BioBuzzAutoDriveForward, this is time based: each move runs the motors for a set
 * number of seconds. Longer time = further. Test with a charged battery.
 */
public abstract class BioBuzzAutoPark extends LinearOpMode {

    // How fast to drive, from 0 (stopped) to 1 (full speed). Slower is more repeatable.
    public static final double DRIVE_POWER = 0.4;

    // Step 1: how long to drive forward, in seconds.
    public static final double FORWARD_TIME_SECONDS = 1.0;

    // Step 2: how long to strafe sideways, in seconds. Mecanum wheels move a bit slower
    // sideways than forwards, so this may need to be longer than you'd expect.
    public static final double STRAFE_TIME_SECONDS = 1.0;

    // Step 3: how long to drive backwards, in seconds. Set this the same as
    // FORWARD_TIME_SECONDS to end up roughly level with where you started.
    public static final double REVERSE_TIME_SECONDS = 1.0;

    // Short stop between moves so the robot settles before changing direction.
    public static final double PAUSE_SECONDS = 0.25;

    private DcMotor leftFrontDrive = null;
    private DcMotor leftBackDrive = null;
    private DcMotor rightFrontDrive = null;
    private DcMotor rightBackDrive = null;

    private final ElapsedTime timer = new ElapsedTime();

    /*
     * Each version answers this one question: which way do we strafe?
     * Return 1 for right, -1 for left.
     */
    protected abstract double strafeDirection();

    @Override
    public void runOpMode() {
        /*
         * Set up the drive motors exactly like the teleop does.
         */
        leftFrontDrive = hardwareMap.get(DcMotor.class, "front_left_drive");
        rightFrontDrive = hardwareMap.get(DcMotor.class, "front_right_drive");
        leftBackDrive = hardwareMap.get(DcMotor.class, "back_left_drive");
        rightBackDrive = hardwareMap.get(DcMotor.class, "back_right_drive");

        leftFrontDrive.setDirection(DcMotor.Direction.REVERSE);
        rightFrontDrive.setDirection(DcMotor.Direction.FORWARD);
        leftBackDrive.setDirection(DcMotor.Direction.REVERSE);
        rightBackDrive.setDirection(DcMotor.Direction.FORWARD);

        leftFrontDrive.setZeroPowerBehavior(BRAKE);
        rightFrontDrive.setZeroPowerBehavior(BRAKE);
        leftBackDrive.setZeroPowerBehavior(BRAKE);
        rightBackDrive.setZeroPowerBehavior(BRAKE);

        String side = strafeDirection() > 0 ? "right" : "left";
        telemetry.addData("Status", "Ready - forward, strafe %s, reverse", side);
        telemetry.update();

        waitForStart();

        // Step 1: drive forward.
        drive(DRIVE_POWER, 0, FORWARD_TIME_SECONDS, "Driving forward");
        pause();

        // Step 2: strafe sideways (left or right depending on the version).
        drive(0, DRIVE_POWER * strafeDirection(), STRAFE_TIME_SECONDS, "Strafing " + side);
        pause();

        // Step 3: drive backwards.
        drive(-DRIVE_POWER, 0, REVERSE_TIME_SECONDS, "Reversing");

        stopDrive();
        telemetry.addData("Status", "Parked");
        telemetry.update();
    }

    /*
     * Drive for a set time, then stop. This uses the same mecanum math as the teleop:
     * forward > 0 drives forward, strafe > 0 slides right, strafe < 0 slides left.
     */
    private void drive(double forward, double strafe, double seconds, String status) {
        leftFrontDrive.setPower(forward + strafe);
        rightFrontDrive.setPower(forward - strafe);
        leftBackDrive.setPower(forward - strafe);
        rightBackDrive.setPower(forward + strafe);

        timer.reset();
        while (opModeIsActive() && timer.seconds() < seconds) {
            telemetry.addData("Status", status);
            telemetry.addData("Time", "%.1f of %.1f s", timer.seconds(), seconds);
            telemetry.update();
        }

        stopDrive();
    }

    private void pause() {
        timer.reset();
        while (opModeIsActive() && timer.seconds() < PAUSE_SECONDS) {
            idle();
        }
    }

    private void stopDrive() {
        leftFrontDrive.setPower(0);
        rightFrontDrive.setPower(0);
        leftBackDrive.setPower(0);
        rightBackDrive.setPower(0);
    }
}
