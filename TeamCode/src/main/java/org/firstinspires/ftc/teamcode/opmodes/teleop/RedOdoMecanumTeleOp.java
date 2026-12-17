package org.firstinspires.ftc.teamcode.opmodes.teleop;

import com.bylazar.telemetry.PanelsTelemetry;
import com.bylazar.telemetry.TelemetryManager;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

import org.firstinspires.ftc.teamcode.abstractions.IntakeSect.IntakeMotor;
import org.firstinspires.ftc.teamcode.abstractions.IntakeSect.HoodServo;
import org.firstinspires.ftc.teamcode.abstractions.OpModeStorage;
import org.firstinspires.ftc.teamcode.abstractions.OuttakeSect.OuttakeMotor;
import org.firstinspires.ftc.teamcode.abstractions.LimelightSect.LimelightServo;
import org.firstinspires.ftc.teamcode.abstractions.PollenSect.PollenServo;
import org.firstinspires.ftc.teamcode.pedro.Constants;

import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;

// Red Alliance Tags - 30-37
// Blue Alliance Tags - 38-45

@TeleOp
public class RedOdoMecanumTeleOp extends OpMode {
    DcMotor rf, lf, rr, lr;
    IntakeMotor intake_motor;
    OuttakeMotor outtake_motor;
    PollenServo pollen_servo;
    HoodServo hood_servo;
    LimelightServo limelight_servo;
    TelemetryManager panelsTelemetry;
//    private Limelight3A limelight;
    private static final double kp_turn = 0.03;
    private static final double max_speed = 1.0;
    private Follower follower;
    boolean pservoup = false;
    Pose repose;
    Pose redhive1 = new Pose(57.75,55.75,0);
    Pose redhive2 = new Pose(57.75,91.75,0);
    Pose bluehive1 = new Pose(84.75,54.75,0);
    Pose bluehive2 = new Pose(84.75,84.75,0);

    boolean hoodservoup = false;
    @Override
    public void init() {
        rf = hardwareMap.get(DcMotor.class, "rf");
        lf = hardwareMap.get(DcMotor.class, "lf");
        rr = hardwareMap.get(DcMotor.class, "rr");
        lr = hardwareMap.get(DcMotor.class, "lr");

        lf.setDirection(DcMotorSimple.Direction.FORWARD);
        lr.setDirection(DcMotorSimple.Direction.FORWARD);
        rf.setDirection(DcMotorSimple.Direction.FORWARD);
        rr.setDirection(DcMotorSimple.Direction.FORWARD);

        rf.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        lf.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rr.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        lr.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        intake_motor = new IntakeMotor(this);
        outtake_motor = new OuttakeMotor(this);
        pollen_servo = new PollenServo(this);
        hood_servo = new HoodServo(this);
        limelight_servo = new LimelightServo(this);

        panelsTelemetry = PanelsTelemetry.INSTANCE.getTelemetry();

        follower = Constants.create(hardwareMap);
        Pose autoPose = OpModeStorage.autonomousEndPose;

        follower.setPose(autoPose);

        telemetry.addData("Auto X", autoPose.x());
        telemetry.addData("Auto Y", autoPose.y());
        telemetry.addData("Auto Heading", autoPose.heading());
        telemetry.update();

//        limelight = hardwareMap.get(Limelight3A.class, "limelight");
//        limelight.pipelineSwitch(0);

    }
//    @Override
//    public void start() {
//        limelight.start();
//    }

    @Override
    public void loop() {
        double x = gamepad1.left_stick_x * 1.1;
        double y = -gamepad1.left_stick_y;
        double rx = gamepad1.right_stick_x;
        follower.update();
        if (gamepad1.circle) {
            repose = new Pose(135.25, 6.5, 0);
            follower.setPose(repose);
        }

        Pose currentPose = follower.pose();

        double robotX = currentPose.x();
        double robotY = currentPose.y();
        double robotHeading = currentPose.heading();
//        double final_rx = rx;
//
//        LLResult ll_result = limelight.getLatestResult();
//        if(ll_result != null && ll_result.isValid()){
//            double tx = ll_result.getTx();
//            if(gamepad1.left_trigger > 0.1){
//                telemetry.addLine("Apriltag Detected - Aligning Close");
//                double close_turn_error = tx;
//                double close_turn_power = close_turn_error * kp_turn;
//                final_rx = Math.min(Math.abs(close_turn_power), max_speed) * Math.signum(close_turn_power);
//            }
//            else if(gamepad1.right_trigger > 0.1){
//                telemetry.addLine("Apriltag Detected - Aligning Far");
//                double far_turn_error = tx;
//                double far_turn_power = far_turn_error * kp_turn;
//                final_rx = Math.min(Math.abs(far_turn_power), max_speed) * Math.signum(far_turn_power);
//            }
//        }

        double denominator = Math.max(Math.abs(y) + Math.abs(x) + Math.abs(rx), 1);
        lf.setPower((y + x + rx) / denominator);
        lr.setPower((y - x + rx) / denominator);
        rf.setPower((y - x - rx) / denominator);
        rr.setPower((y + x - rx) / denominator);

        if (gamepad1.left_bumper) {
            intake_motor.intake_intake();
        } else if (gamepad1.right_bumper) {
            intake_motor.intake_outtake();
        } else {
            intake_motor.intake_stop();
        }

        if (gamepad1.left_trigger > 0.1) {
            outtake_motor.outtake_close();
            Pose pose = follower.pose();



//            double targetY = pose.y() > 70 ? 86 : 56;
//
//            double errorX = 57 - pose.x();
//            double errorY = targetY - pose.y();
//
//            double targetAngle = Math.atan2(errorY, errorX);
//            double turnError = targetAngle - pose.heading();
//
//// Normalize angle
//            turnError = Math.atan2(Math.sin(turnError), Math.cos(turnError));
//
//            double turn = turnError * 0.5;
//            double drive = Math.hypot(errorX, errorY) * 0.03;

        } else if (gamepad1.right_trigger > 0.1) {
            outtake_motor.outtake_far();
        } else {
            outtake_motor.outtake_stop();
        }

//        if (gamepad1.dpad_up && pservoup) {
//            pollen_servo.pollenServo_down();
//            pservoup = false;
//        }
//        else if(gamepad1.dpad_up) {
//            pollen_servo.pollenServo_up();
//            pservoup = true;
//        }
//
//        if(gamepad1.dpad_left){
//            pollen_servo.pollenServo_down();
//        }
//        else if(gamepad1.dpad_right){
//            pollen_servo.pollenServo_up();
//        }

//        if (gamepad1.dpadUpWasPressed() && !pservoup) {
//            pollen_servo.pollenServo_up();
//            pservoup = true;
//        }
//        else if(gamepad1.dpadUpWasPressed() && pservoup){
//            pollen_servo.pollenServo_down();
//            pservoup = false;
//        }
//
//        if (gamepad1.dpadLeftWasPressed() && !hoodup) {
//            hood_servo.hoodServo_down();
//            hoodup = true;
//        } else if (gamepad1.dpadLeftWasPressed() && hoodup) {
//            hood_servo.hoodServo_up();
//            hoodup = false;
////        }
//        if(gamepad1.dpad_down){
//            pol  len_servo.pollenServo_down();
//        }
//        else if(gamepad1.dpad_up){
//            pollen_servo.pollenServo_up();
//        }
        if (gamepad1.cross) {
            limelight_servo.limelightServo_up();
        } else if (gamepad1.triangle) {
            limelight_servo.limelightServo_down();
        }

        if (gamepad1.dpad_left) {
            hood_servo.hoodServo_up();
            hoodservoup = true;
        } else if (gamepad1.dpad_right) {
            hood_servo.hoodServo_down();
            hoodservoup = false;
        }

        if (gamepad1.dpad_down) {
            pollen_servo.pollenServo_down();
            pservoup = false;
        } else if (gamepad1.dpad_up) {
            pollen_servo.pollenServo_up();
            pservoup = true;
        }
        telemetry.addData("Servo: ", pservoup);
        telemetry.addData("Hood: ", hoodservoup);
        telemetry.addData("Outtake Velocity: ", outtake_motor.getVel());
        telemetry.addData("Pose",currentPose);
        telemetry.addData("gello",8);
        panelsTelemetry.addData("Servo: ", pservoup);
        panelsTelemetry.addData("Hood", hoodservoup);
        panelsTelemetry.addData("Outtake1velocity: ", outtake_motor.getVel());
        panelsTelemetry.update();
        telemetry.update();
    }
}
