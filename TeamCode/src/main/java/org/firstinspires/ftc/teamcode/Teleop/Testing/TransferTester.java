package org.firstinspires.ftc.teamcode.Teleop.Testing;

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
@TeleOp (name = "Transfer Test", group = "testing")
public class TransferTester extends OpMode{
    public Intake intake;
    GamepadEx gp1, gp2;
    public double intake_power = 0.7;
    public Shooter shooter;
    private static final double incr_decr_RPM = 50;
    private Follower follower;

    @Override
    public void init() {
        //intake stuff
        this.intake = new Intake(this);

        //shooter stuff
        this.shooter = new Shooter(this);
        shooter.enable();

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

        if (gp1.wasJustPressed(GamepadKeys.Button.A)) {
            intake.setPower(intake_power);
        }
        if (gp1.wasJustPressed(GamepadKeys.Button.B)){
            intake.startIntake();
        }
        if (gp1.wasJustPressed(GamepadKeys.Button.Y)){
            intake.reverseIntake(-intake_power);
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

        //testing tranfer
//        if(gp2.wasJustPressed((GamepadKeys.Button.X))){
//            intake.openGate();
//            intake.setPower(intake_power);
//        }
//        if (gp2.wasJustPressed((GamepadKeys.Button.Y))){
//            intake.closeGate();
//            intake.setPower(0);
//        }

        //can use this just to test the shooter
        if (gp2.wasJustPressed(GamepadKeys.Button.A)){
            Shooter.targetRPM += incr_decr_RPM;
        }
        if (gp2.wasJustPressed(GamepadKeys.Button.B)){
            Shooter.targetRPM -= incr_decr_RPM;
        }
        if (gp2.wasJustPressed(GamepadKeys.Button.Y)){
            shooter.reset();
        }

        shooter.periodic();

        follower.manual(
                -gamepad1.left_stick_y,
                -gamepad1.left_stick_x,
                -gamepad1.right_stick_x
        );

        follower.update();
        telemetry.addData("Robot X", follower.pose().x());
        telemetry.addData("Robot Y", follower.pose().y());
        telemetry.addData("Robot heading", Math.toDegrees(follower.pose().heading()));


        telemetry.addData("Intake Power", intake.intakeMotor.get());
        telemetry.addData("Intake Encoder Position", intake.intakeMotor.getCurrentPosition());

        telemetry.addData("TargetRPM: ", shooter.getTargetRPM());
        telemetry.addData("CurrentRPM: ", shooter.getRPM());
        telemetry.addData("At Speed: ", shooter.checkSpeed());
        telemetry.update();
    }
}
