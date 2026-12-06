package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.util.ElapsedTime;


/**
 * Boilerplate wireless operation code
 *
 * @author Cooper Noyes (@The29thElement)
 * @version 01.0.0
 */


@TeleOp (name = "TeleOp")

public class BasicTeleOp extends LinearOpMode {

    // Create an instance of your config/hardware class
    DriveConfig driveTrain = new DriveConfig();

    @Override

    public void runOpMode() {
        // Automatically maps and configures all motors from the single file
        driveTrain.init(hardwareMap);

        waitForStart();

        while (opModeIsActive()) {
            double y = -gamepad1.left_stick_y;
            double x = gamepad1.left_stick_x;
            double rx = gamepad1.right_stick_x;

            driveTrain.frontLeft.setPower(y + x + rx);
            driveTrain.backLeft.setPower(y - x + rx);
            driveTrain.frontRight.setPower(y - x - rx);
            driveTrain.backRight.setPower(y + x - rx);
        }
    }
}