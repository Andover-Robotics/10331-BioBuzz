package org.firstinspires.ftc.teamcode.Teleop;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.arcrobotics.ftclib.gamepad.GamepadEx;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Teleop.Subsystems.Intake;
import org.firstinspires.ftc.teamcode.Teleop.Subsystems.Shooter;
import org.firstinspires.ftc.teamcode.pedro.Constants;

@TeleOp
public class MainTeleOp extends OpMode {
    Bot bot;
    private Follower follower;

    @Override
    public void init() {
        TelemetryPacket packet = new TelemetryPacket();
        follower = Constants.create(hardwareMap);

        //put telemetry that needs to be displayed after initialization
        //also anything bot needs to prepare before teleop starts
        telemetry.update();
    }

    @Override
    public void loop() {

        double distToGoal = bot.getDistanceToHive();
        double targetRPM = bot.shooter.getInterpolatedRPM(distToGoal);

        if (gamepad1.aWasPressed()){
            bot.teleOpIntake();
        }
        if (gamepad1.bWasPressed()){
            bot.reverseIntake();
        }

        if (gamepad2.aWasPressed()){
            bot.shooter.setTargetRPM(targetRPM);
        }

        double forward =-gamepad1.left_stick_y;
        double lateral = gamepad1.left_stick_x;
        double turn = gamepad1.right_stick_x;
        follower.manual(forward, lateral, turn);
        Pose robotPose = follower.pose();

        //bot.intake.closeGate().schedule();

        bot.shooter.periodic();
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
