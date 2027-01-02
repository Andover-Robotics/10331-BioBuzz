package org.firstinspires.ftc.teamcode.Teleop.Testing;

import com.seattlesolvers.solverslib.gamepad.GamepadEx;
import com.seattlesolvers.solverslib.gamepad.GamepadKeys;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Teleop.Subsystems.Intake;
import org.firstinspires.ftc.teamcode.Teleop.Subsystems.Shooter;
//test everything
@TeleOp (name = "Gate Test", group = "testing")
public class GateTest extends OpMode{
    public Intake intake;
    GamepadEx gp1;
    public double intake_power = 0.7;
    private static final double incr_decr_RPM = 50;

    @Override
    public void init() {
        //intake stuff
        this.intake = new Intake(this);

        //misc
        gp1 = new GamepadEx(gamepad1);
        telemetry.addData("Status","Initialized. Press Play");
        telemetry.update();
    }

    @Override
    public void loop(){

        //use this to test intake
        gp1.readButtons();

        if (gp1.wasJustPressed(GamepadKeys.Button.A)) {
            intake.setPower(intake_power);
        }
        if (gp1.wasJustPressed(GamepadKeys.Button.B)){
            intake.reverseIntake(intake_power);
        }
        if (gp1.wasJustPressed((GamepadKeys.Button.X))){
            intake.stopIntake();
        }
        //testing gate
        if (gp1.wasJustPressed(GamepadKeys.Button.DPAD_DOWN)){
            intake.closeGate();
        }
        if (gp1.wasJustPressed(GamepadKeys.Button.DPAD_UP)){
            intake.openGate();
        }




        telemetry.addData("Intake Power", intake.intakeMotor.get());
        telemetry.addData("Intake Encoder Position", intake.intakeMotor.getCurrentPosition());

        telemetry.update();
    }
}
