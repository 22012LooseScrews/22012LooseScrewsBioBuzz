package org.firstinspires.ftc.teamcode.opmodes.autonomous;

import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.*;
import static com.pedropathing.ivy.groups.Groups.deadline;
import static com.pedropathing.ivy.groups.Groups.parallel;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

import org.firstinspires.ftc.teamcode.abstractions.IntakeSect.IntakeMotor;
import org.firstinspires.ftc.teamcode.abstractions.IntakeSect.HoodServo;
import org.firstinspires.ftc.teamcode.abstractions.OuttakeSect.OuttakeMotor;
import org.firstinspires.ftc.teamcode.abstractions.LimelightSect.LimelightServo;
import org.firstinspires.ftc.teamcode.abstractions.PollenSect.PollenServo;
import org.firstinspires.ftc.teamcode.abstractions.OpModeStorage;

import org.firstinspires.ftc.teamcode.pedro.Constants;

@Autonomous(name = "M2TwoShootPark", group = "Autonomous")
public class M2TwoShootPark extends LinearOpMode {
    DcMotor rf, lf, rr, lr;
    IntakeMotor intake_motor;
    OuttakeMotor outtake_motor;
    PollenServo pollen_servo;
    HoodServo hood_servo;
    LimelightServo limelight_servo;
    private Follower follower;
    private OpModeStorage opModeStorage;

    private final PoseFactory poseFactory = PoseFactory.degrees();
    public Pose hi;

    private final Pose start = poseFactory.of(53, 8.8422, 90);
    private final Pose path1 = poseFactory.of(56.85, 12.66, 90);
    private final Pose point2Start = poseFactory.of(56.85, 12.66, 90);
    private final Pose point2 = poseFactory.of(20.1006, 46.7883, 180);
    private final Pose point3Start = poseFactory.of(20.1006, 46.7883, 180);
    private final Pose point3 = poseFactory.of(12.0, 46.79, 180);
    private final Pose point4Start = poseFactory.of(12.0, 46.79, 180);
    private final Pose point4 = poseFactory.of(24.1682, 46.79, 180);
    private final Pose point5Start = poseFactory.of(24.1682, 46.79, 180);
    private final Pose point5 = poseFactory.of(18.7234, 46.79, 180);
    private final Pose point6Start = poseFactory.of(18.7234, 46.79, 180);
    private final Pose point6 = poseFactory.of(30.8958, 130.0977, 305);
    private final Pose parkl = poseFactory.of(13, 98, 0);
    private final Pose point7Start = poseFactory.of(30.8958, 130.0977, 305);
    private final Pose point7 = poseFactory.of(18, 48, 0);
    private final Pose point8Start = poseFactory.of(46.71, 123.1275, 90);
    private final Pose point8 = poseFactory.of(46.71, 129.1539, 90);
    private final Pose point9 = poseFactory.of(46.709, 122.4474, 89.9919);
    private final Pose point10Start = poseFactory.of(46.709, 122.4474, 90);
    private final Pose point10 = poseFactory.of(46.7455, 122.9702, 90);
    private final Pose point11Start = poseFactory.of(46.7455, 122.9702, 90);
    private final Pose point11 = poseFactory.of(31.6309, 129.9591, 305);
    private final Pose point12Start = poseFactory.of(31.6309, 129.9591, 305);
    private final Pose point12 = poseFactory.of(15.9522, 120.4211, 0);


    // Autonomous routine
    public Command shootfar() {
        return sequential(
                instant(() -> hood_servo.hoodServo_up()),
                instant(() -> outtake_motor.outtake_close()),
                instant(() -> pollen_servo.pollenServo_up()),
                waitMs(2500),
                instant(() -> intake_motor.intake_slow()),
                waitMs(2000),
                instant(() -> outtake_motor.outtake_stop())
        );
    }
    public Command intakeflower1() {
        return sequential(
                instant(() -> hood_servo.hoodServo_down()),
                instant(() -> pollen_servo.pollenServo_down()),
                instant(() -> intake_motor.intake_intake()),
                follow(follower, path3()),
                waitMs(1500),
                instant(() -> intake_motor.intake_stop()),
                follow(follower, path4()),
                follow(follower, path5())

        );
    }
    public Command timedintakeflower1() {
        return deadline(
                waitMs(3500),
                instant(() -> hood_servo.hoodServo_down()),
                instant(() -> pollen_servo.pollenServo_down()),
                instant(() -> intake_motor.intake_intake()),
                follow(follower, path3()),
                waitMs(1500),
                instant(() -> intake_motor.intake_stop()),
                follow(follower, path4()),
                follow(follower, path5())
        );
    }
    public Command timedintakeflower2() {
        return deadline(
                waitMs(3500),
                instant(() -> intake_motor.intake_intake()),
                instant(() -> pollen_servo.pollenServo_down()),
                follow(follower, path6()),
                waitMs(3000),
                instant(() -> intake_motor.intake_stop())
        );
    }
    public Command intakeflower2() {
        return sequential(
                instant(() -> intake_motor.intake_intake()),
                instant(() -> pollen_servo.pollenServo_down()),
                follow(follower, path6()),
                waitMs(3000),
                instant(() -> intake_motor.intake_stop())
        );
    }
    public Command otherside() {
        return parallel(
                follow(follower,path4()),
                instant(() -> hood_servo.hoodServo_up())
        );
    }
    public Command autoRoutine() {
        return sequential(
                follow(follower, path1()),
                shootfar(),
                instant(() -> hood_servo.hoodServo_down()),
                follow(follower, path2()),
                intakeflower1(),
//                follow(follower, path3()),
//                follow(follower, path4()),
//                follow(follower, path5()),
                follow(follower, path6()),
                shootfar(),
                follow(follower, path7()),
                follow(follower, path8()),
                instant(() -> intake_motor.intake_stop())
        );
    }


    @Override
    public void runOpMode() {
        Scheduler.reset();

        rf = hardwareMap.get(DcMotor.class, "rf");
        lf = hardwareMap.get(DcMotor.class, "lf");
        rr = hardwareMap.get(DcMotor.class, "rr");
        lr = hardwareMap.get(DcMotor.class, "lr");

        rf.setDirection(DcMotorSimple.Direction.REVERSE);
        rr.setDirection(DcMotorSimple.Direction.REVERSE);

        rf.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        lf.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rr.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        lr.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        intake_motor = new IntakeMotor(this);
        outtake_motor = new OuttakeMotor(this);
        pollen_servo = new PollenServo(this);
        hood_servo = new HoodServo(this);
        limelight_servo = new LimelightServo(this);

        follower = Constants.create(hardwareMap);
        follower.setPose(start);
        follower.update();
        opModeStorage = new OpModeStorage(follower);

        waitForStart();
        schedule(autoRoutine());

        while (opModeIsActive()) {
            follower.update();
            Scheduler.execute();

            telemetry.addData("x", follower.pose().x());
            telemetry.addData("y", follower.pose().y());
            telemetry.addData("heading", follower.pose().heading());
            telemetry.addData("Saved Auto Pose", OpModeStorage.autonomousEndPose);

            if (follower.currentPath() != null) {
                telemetry.addData("Current path distance remaining", follower.distanceToEndpoint());
                telemetry.addData("Path number", follower.pathIndex());
            }

            telemetry.update();
            opModeStorage.sendPose();
        }
        opModeStorage.sendPose();
    }


    public Path path1() {return Paths.line(start, path1).linear(start, path1);}

    public Path path2() {
        return Paths.line(point2Start, point2).linear(point2Start, point2);
    }

    public Path path3() {
        return Paths.line(point3Start, point3).linear(point3Start, point3);
    }

    public Path path4() {
        return Paths.line(point4Start, point4).linear(point4Start, point4);
    }

    public Path path5() {
        return Paths.line(point5Start, point5).linear(point5Start, point5);
    }

    public Path path6() {
        return Paths.line(point6Start, path1).linear(point6Start, path1);
    }

    public Path path7() {
        return Paths.line(point2Start, point7).linear(point2Start, point7);
    }

    public Path path8() {
        return Paths.line(point7, parkl).linear(point7, parkl);
    }

    public Path path9() {
        return Paths.line(point8, point9).reverseTangent();
    }

    public Path path10() {
        return Paths.line(point10Start, point10).linear(point10Start, point10);
    }

    public Path path11() {
        return Paths.line(point11Start, point11).linear(point11Start, point11);
    }

    public Path path12() {
        return Paths.line(point12Start, point12).linear(point12Start, point12);
    }
}
