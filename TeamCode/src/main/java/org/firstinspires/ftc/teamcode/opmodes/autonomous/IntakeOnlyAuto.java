package org.firstinspires.ftc.teamcode.opmodes.autonomous;

import com.pedropathing.ivy.Scheduler;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.abstractions.IntakeSect.IntakeMotor;
import org.firstinspires.ftc.teamcode.abstractions.OpModeStorage;

@Autonomous
public class IntakeOnlyAuto extends LinearOpMode {
    IntakeMotor intake_motor;
    @Override
    public void runOpMode() throws InterruptedException {
        intake_motor = new IntakeMotor(this);
        while (opModeIsActive()) {
            intake_motor.intake_intake();
        }
    }
}
