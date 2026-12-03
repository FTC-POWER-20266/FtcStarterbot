package org.firstinspires.ftc.teamcode;

import static com.qualcomm.robotcore.hardware.DcMotor.ZeroPowerBehavior.BRAKE;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.util.ElapsedTime;

/*
 * A super simple autonomous: drive straight forward for a short time, then stop.
 *
 * This uses the same drive motor names and directions as BioBuzzTeleopScrimmage, so if the
 * robot drives forward correctly in teleop it will drive forward here too.
 *
 * It's "time based": we don't measure distance, we just run the motors for a set number of
 * seconds. To change how far the robot goes, change DRIVE_TIME_SECONDS (longer = further)
 * or DRIVE_POWER (higher = faster and further). Battery charge affects this a bit, so test
 * with a charged battery like you'll have at the match.
 */
@Autonomous(name = "BioBuzz Auto Drive Forward", group = "StarterBot")
public class BioBuzzAutoDriveForward extends LinearOpMode {

    // How fast to drive, from 0 (stopped) to 1 (full speed). Slower is more repeatable.
    public static final double DRIVE_POWER = 0.4;

    // How long to drive forward, in seconds.
    public static final double DRIVE_TIME_SECONDS = 1.0;

    private DcMotor leftFrontDrive = null;
    private DcMotor leftBackDrive = null;
    private DcMotor rightFrontDrive = null;
    private DcMotor rightBackDrive = null;

    private final ElapsedTime timer = new ElapsedTime();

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

        // BRAKE makes the robot stop quickly instead of coasting when we cut the power.
        leftFrontDrive.setZeroPowerBehavior(BRAKE);
        rightFrontDrive.setZeroPowerBehavior(BRAKE);
        leftBackDrive.setZeroPowerBehavior(BRAKE);
        rightBackDrive.setZeroPowerBehavior(BRAKE);

        telemetry.addData("Status", "Ready - will drive forward %.1f s at %.0f%% power",
                DRIVE_TIME_SECONDS, DRIVE_POWER * 100);
        telemetry.update();

        // Wait here until the driver presses START.
        waitForStart();

        /*
         * Drive forward. All four wheels get the same power, which makes a mecanum robot
         * go straight forward (the same as pushing the left stick straight up in teleop).
         */
        timer.reset();
        setDrivePower(DRIVE_POWER);

        // Keep driving until the time is up, or until the OpMode is stopped.
        while (opModeIsActive() && timer.seconds() < DRIVE_TIME_SECONDS) {
            telemetry.addData("Status", "Driving forward");
            telemetry.addData("Time", "%.1f of %.1f s", timer.seconds(), DRIVE_TIME_SECONDS);
            telemetry.update();
        }

        // Stop all the wheels.
        setDrivePower(0);

        telemetry.addData("Status", "Done");
        telemetry.update();
    }

    private void setDrivePower(double power) {
        leftFrontDrive.setPower(power);
        rightFrontDrive.setPower(power);
        leftBackDrive.setPower(power);
        rightBackDrive.setPower(power);
    }
}
