package org.firstinspires.ftc.teamcode;


import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple.Direction;
import com.qualcomm.robotcore.hardware.HardwareMap;

/**
 * Drive train startup
 *
 * @author Cooper Noyes (@The29thElement)
 * @version 01.0.0
 */

public class DriveConfig {

    //map names
    public static final String FRONT_LEFT_NAME  = "frontLeft";
    public static final String FRONT_RIGHT_NAME = "frontRight";
    public static final String BACK_LEFT_NAME   = "backLeft";
    public static final String BACK_RIGHT_NAME  = "backRight";

    //map directions
    public static final Direction FRONT_LEFT_DIR  = Direction.REVERSE;
    public static final Direction FRONT_RIGHT_DIR = Direction.FORWARD;
    public static final Direction BACK_LEFT_DIR   = Direction.REVERSE;
    public static final Direction BACK_RIGHT_DIR  = Direction.FORWARD;

    //map zero power
    public static final DcMotor.ZeroPowerBehavior DRIVE_ZERO_POWER = DcMotor.ZeroPowerBehavior.BRAKE;

    //create objects
    public DcMotorEx frontLeft;
    public DcMotorEx frontRight;
    public DcMotorEx backLeft;
    public DcMotorEx backRight;

    //init
    public void init(HardwareMap hwMap) {
        // Map hardware
        frontLeft  = hwMap.get(DcMotorEx.class, FRONT_LEFT_NAME);
        frontRight = hwMap.get(DcMotorEx.class, FRONT_RIGHT_NAME);
        backLeft   = hwMap.get(DcMotorEx.class, BACK_LEFT_NAME);
        backRight  = hwMap.get(DcMotorEx.class, BACK_RIGHT_NAME);

        // Apply directions
        frontLeft.setDirection(FRONT_LEFT_DIR);
        frontRight.setDirection(FRONT_RIGHT_DIR);
        backLeft.setDirection(BACK_LEFT_DIR);
        backRight.setDirection(BACK_RIGHT_DIR);

        // Apply zero power behavior
        frontLeft.setZeroPowerBehavior(DRIVE_ZERO_POWER);
        frontRight.setZeroPowerBehavior(DRIVE_ZERO_POWER);
        backLeft.setZeroPowerBehavior(DRIVE_ZERO_POWER);
        backRight.setZeroPowerBehavior(DRIVE_ZERO_POWER);

        // Reset encoders
        frontLeft.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        frontRight.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        backLeft.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        backRight.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

        // Set default run mode
        frontLeft.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        frontRight.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        backLeft.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        backRight.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
    }
}
