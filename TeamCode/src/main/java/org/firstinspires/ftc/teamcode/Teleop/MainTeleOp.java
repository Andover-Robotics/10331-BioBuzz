package org.firstinspires.ftc.teamcode.Teleop;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.arcrobotics.ftclib.gamepad.GamepadEx;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotorEx;

import org.firstinspires.ftc.teamcode.Teleop.Subsystems.Intake;
import org.firstinspires.ftc.teamcode.Teleop.Subsystems.Shooter;
import org.firstinspires.ftc.teamcode.pedro.Constants;

@TeleOp
public class MainTeleOp extends OpMode {
    Bot bot;
    private Follower follower;
    private DcMotorEx intakeMotor = null;


    @Override
    public void init() {
        TelemetryPacket packet = new TelemetryPacket();
        intakeMotor = hardwareMap.get(DcMotorEx.class, "intake");
        intakeMotor.setDirection(DcMotorEx.Direction.FORWARD);

        follower = Constants.create(hardwareMap);

        //put telemetry that needs to be displayed after initialization
        //also anything bot needs to prepare before teleop starts
        telemetry.update();
    }

    @Override
    public void loop() {

        //double distToGoal = bot.getDistanceToHive();
        //double targetRPM = bot.shooter.getInterpolatedRPM(distToGoal);

        if (gamepad1.left_trigger_pressed){
            bot.teleOpIntake();
        }
        if (gamepad1.right_trigger_pressed){
            bot.reverseIntake();
        }

        if (gamepad2.left_trigger_pressed){
            bot.gateAction();
        }



        double forward =-gamepad1.left_stick_y;
        double lateral = gamepad1.left_stick_x;
        double turn = gamepad1.right_stick_x;
        follower.manual(forward, lateral, turn);
        Pose robotPose = follower.pose();

        //bot.intake.closeGate().schedule();

        TelemetryPacket packet = new TelemetryPacket();

        //put all controller commands here
        //add any telemetry
        telemetry.addData("Robot X", robotPose.x());
        telemetry.addData("Robot Y", robotPose.y());
        telemetry.addData("Robot heading", Math.toDegrees(robotPose.heading()));



        follower.update();
        telemetry.update();

    }
}
