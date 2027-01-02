package org.firstinspires.ftc.teamcode.Teleop;

import com.seattlesolvers.solverslib.gamepad.GamepadEx;
import com.seattlesolvers.solverslib.gamepad.GamepadKeys;
import com.pedropathing.follower.Follower;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Teleop.Subsystems.Intake;
import org.firstinspires.ftc.teamcode.Teleop.Subsystems.Shooter;
import org.firstinspires.ftc.teamcode.pedro.Constants;

//test everything
@TeleOp (name = "ScrimChoppedTeleOp", group = "testing")
public class ScrimChoppedTeleOp extends OpMode{
    public Intake intake;
    GamepadEx gp1, gp2;
    public double intake_power = 0.7;
    private Follower follower;

    @Override
    public void init() {
        //intake stuff
        this.intake = new Intake(this);
        follower = Constants.create(hardwareMap);
        //misc
        gp1 = new GamepadEx(gamepad1);
        gp2 = new GamepadEx(gamepad2);
        telemetry.addData("Status","Initialized. Press Play");
        telemetry.update();
    }

    @Override
    public void loop(){

        //use this to test intake
        gp1.readButtons();
        gp2.readButtons();

        if (gp2.wasJustPressed(GamepadKeys.Button.A)) {
            intake.setPower(intake_power);
        }
        if (gp2.wasJustPressed(GamepadKeys.Button.B)){
            intake.reverseIntake(-intake_power);
        }
        if (gp2.wasJustPressed(GamepadKeys.Button.Y)){
            intake.setPower(0.4);
        }
        if (gp2.wasJustPressed((GamepadKeys.Button.X))){
            intake.stopIntake();
        }
        //testing gate
        if (gp2.wasJustPressed(GamepadKeys.Button.DPAD_DOWN)){
            intake.closeGate();
        }
        if (gp2.wasJustPressed(GamepadKeys.Button.DPAD_UP)){
            intake.openGate();
        }


        follower.manual(
                -gamepad1.left_stick_y,
                gamepad1.left_stick_x,
                gamepad1.right_stick_x
        );

        follower.update();


        telemetry.addData("Intake Power", intake.intakeMotor.get());
        telemetry.addData("Intake Encoder Position", intake.intakeMotor.getCurrentPosition());

        telemetry.update();
    }
}
