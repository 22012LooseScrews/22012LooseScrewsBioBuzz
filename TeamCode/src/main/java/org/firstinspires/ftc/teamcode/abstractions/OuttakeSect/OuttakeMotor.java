package org.firstinspires.ftc.teamcode.abstractions.OuttakeSect;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

public class OuttakeMotor {
    private DcMotorEx outtakeMotor;
    private DcMotorEx outtakeMotor2;
//    private final double auto_close_rpm = 1575;
    private final double close_rpm = 1500;
    private final double far_rpm = 1600;

    public OuttakeMotor(OpMode opMode) {
        outtakeMotor = opMode.hardwareMap.get(DcMotorEx.class,
                "outtakeMotor");
        outtakeMotor.setDirection(DcMotorSimple.Direction.FORWARD);
        outtakeMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        outtakeMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        outtakeMotor.setVelocityPIDFCoefficients(
                70,
                0,
                0,
                11
        );
        outtakeMotor2 = opMode.hardwareMap.get(DcMotorEx.class, "outtakeMotor2");
        outtakeMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        outtakeMotor2.setDirection(DcMotorSimple.Direction.REVERSE);
        outtakeMotor2.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        outtakeMotor2.setVelocityPIDFCoefficients(
                70,
                0,
                0,
                11
        );
    }

//    public void auto_outtake_close() {
//        outtakeMotor.setVelocityPIDFCoefficients(
//                80,
//                0,
//                0,
//                12.365
//        );
//        outtakeMotor.setVelocity(-auto_close_rpm);
//    }
    public void outtake_close() {
        outtakeMotor.setVelocityPIDFCoefficients(
                200,
                0,
                0,
                13.5
        );
//        outtakeMotor.setVelocity(-close_rpm);
        outtakeMotor.setVelocity(120);
        outtakeMotor2.setVelocity(120);
    }
    public void outtake_far() {
         outtakeMotor.setVelocityPIDFCoefficients(
                120,
                0,
                0,
                13.5
        );
//        outtakeMotor.setVelocity(-far_rpm);
        outtakeMotor.setVelocity(130);
        outtakeMotor2.setVelocity(130);
    }
    public void outtake_stop() {
        outtakeMotor.setVelocity(0);
        outtakeMotor2.setVelocity(0);
    }
    public String getVel(){
        return (outtakeMotor.getVelocity()+" "+outtakeMotor2.getVelocity());
    }
    public void outtake_spec(float x) {
        outtakeMotor.setPower(x);
    }
}
