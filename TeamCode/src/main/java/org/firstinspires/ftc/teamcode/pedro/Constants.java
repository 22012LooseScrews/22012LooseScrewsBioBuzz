package org.firstinspires.ftc.teamcode.pedro;

import com.pedropathing.algorithm.Foresight;
import com.pedropathing.algorithm.ForesightConfig;
import com.pedropathing.controllers.Controller;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Matrix;
import com.pedropathing.math.Vector2D;
import com.pedropathing.revhub.drivetrains.Mecanum;
import com.pedropathing.revhub.drivetrains.MecanumConfig;
import com.pedropathing.revhub.localizers.Encoder;
import com.pedropathing.revhub.localizers.ThreeWheelConfig;
import com.pedropathing.revhub.localizers.ThreeWheelLocalizer;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Constants {
    public static MecanumConfig drivetrainConfig = new MecanumConfig(
            c -> {
                c.frontLeftName.set("lf");
                c.backLeftName.set("lr");
                c.frontRightName.set("rf");
                c.backRightName.set("rr");
                c.frontLeftDirection.set(DcMotorSimple.Direction.FORWARD);
                c.frontRightDirection.set(DcMotorSimple.Direction.REVERSE);
                c.backLeftDirection.set(DcMotorSimple.Direction.FORWARD);
                c.backRightDirection.set(DcMotorSimple.Direction.REVERSE);
                c.manualBrakeMode.set(true);
            }
    );
//    public static ThreeWheelConfig localizerConfig = new ThreeWheelConfig(
//            c -> {
//                c.name.set("threewheel");
//                c.xPodOffset.set(2.187);
//                c.yPodOffset.set(-4.572);
//                c.
//                c.xPodDirection.set(GoBildaPinpointDriver.EncoderDirection.FORWARD);
//                c.yPodDirection.set(GoBildaPinpointDriver.EncoderDirection.FORWARD);
//            }
//    );
    public static ThreeWheelConfig localizerConfig = new ThreeWheelConfig(c -> {
        c.leftEncoderName.set("lf");
        c.rightEncoderName.set("rr");
        c.strafeEncoderName.set("lr");
        c.leftPodY.set(4.703921618311107);
        c.rightPodY.set(-5.80302194801333);
        c.strafePodX.set(-7.052472655423555);
        c.forwardTicksToInches.set(0.0019878673122340506);
        c.strafeTicksToInches.set(0.0020470829068577278);
        c.turnTicksToRadians.set(0.002183609745618814);
        c.leftEncoderDirection.set(Encoder.FORWARD);
        c.rightEncoderDirection.set(Encoder.REVERSE);
        c.strafeEncoderDirection.set(Encoder.REVERSE);
    });
    public static ForesightConfig foresightConfig = new ForesightConfig(
            c -> {
                Controller primaryTranslationalForward = Controller.proportional(0.574172517030864);
                Controller secondaryTranslationalForward = Controller.proportional(0.2121414028706884);
                Controller primaryTranslationalLateral = Controller.proportional(1.636290889136738);
                Controller secondaryTranslationalLateral = Controller.proportional(0.6045657610382181);

                c.forwardTranslational.set(Controller.piecewise(secondaryTranslationalForward).put(2.5, primaryTranslationalForward));
                c.strafeTranslational.set(Controller.piecewise(secondaryTranslationalLateral).put(2.5, primaryTranslationalLateral));

                c.coast.set(Controller.proportionalFeedforward(0.011245882964918729));
                c.brake.set(Controller.proportionalFeedforward(0.009559000520180919));

                c.headingFeedback.set(Controller.proportional(15.334883170767538));
                c.headingBrakeCoefficients.set(Vector2D.cartesian(0.07747361807774604, 0.007125679997984351));

                c.linearBrakeCoefficients.set(Matrix.diag(0.07105837108011115, 0.0704737405614193));
                c.quadraticBrakeCoefficients.set(Matrix.diag(0.002292505534920539, 0.001307909719136849));

                c.maxAchievableForwardVelocity.set(86.64263382509576);
                c.maxAchievableStrafeVelocity.set(62.23695923815742);
                c.naturalForwardDeceleration.set(52.98911538034598);
                c.naturalStrafeDeceleration.set(107.04703788702383);
            }
    );
    public static Follower create(HardwareMap h) {
        return new Follower(
                new ThreeWheelLocalizer(h, localizerConfig),
                new Mecanum(h, drivetrainConfig),
                new Foresight(foresightConfig)
        );
    }
}
