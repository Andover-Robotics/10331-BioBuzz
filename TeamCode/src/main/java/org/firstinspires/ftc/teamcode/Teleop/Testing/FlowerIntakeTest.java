package org.firstinspires.ftc.teamcode.Teleop.Testing;

import com.seattlesolvers.solverslib.gamepad.GamepadKeys;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Teleop.Subsystems.Intake;

@TeleOp
public class FlowerIntakeTest extends OpMode {
    public Intake intake;

    public double intake_power = 0.7;

    @Override
    public void init() {
        this.intake = new Intake(this);
        telemetry.addData("Status","Initialized. Press Play");
        telemetry.update();

    }

    @Override
    public void loop() {

        if (gamepad1.aWasPressed()) {
            intake.setPower(intake_power);
        }
        if (gamepad1.bWasPressed()){
            intake.startIntake();
        }
        if (gamepad1.yWasPressed()){
            intake.reverseIntake(-intake_power);
        }
        if (gamepad1.xWasPressed()) {
            intake.stopIntake();
        }
        if (gamepad1.dpad_down){
            intake.closeGate();
        }
        if (gamepad1.dpad_up){
            intake.openGate();
        }
        if (gamepad1.dpad_left){
            intake.lowerFlowerIntake();
        }
        if (gamepad1.dpad_right){
            intake.raiseFlowerIntake();
        }

        telemetry.addData("Intake Power", intake.intakeMotor.get());
        telemetry.addData("Intake Encoder Position", intake.intakeMotor.getCurrentPosition());

    }
}
