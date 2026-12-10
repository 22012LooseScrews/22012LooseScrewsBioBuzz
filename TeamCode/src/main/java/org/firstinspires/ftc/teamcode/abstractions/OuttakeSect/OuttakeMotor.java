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

        outtakeMotor2 = opMode.hardwareMap.get(DcMotorEx.class, "outtakeMotor2");
        outtakeMotor2.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        outtakeMotor2.setDirection(DcMotorSimple.Direction.FORWARD);
        outtakeMotor2.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

    }


    public void outtake_close() {
        outtakeMotor.setVelocityPIDFCoefficients(
                6.6,
                0,
                0,
                8.2
        );
//        outtakeMotor.setVelocity(-close_rpm);
        outtakeMotor.setVelocity(2400);
        outtakeMotor2.setVelocity(1200);
    }
    public void outtake_far() {
         outtakeMotor.setVelocityPIDFCoefficients(
                50,
                0,
                0,


                8.35
        );
//        outtakeMotor.setVelocity(-far_rpm);
        outtakeMotor.setVelocity(1600);
        outtakeMotor2.setVelocity(1300);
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
