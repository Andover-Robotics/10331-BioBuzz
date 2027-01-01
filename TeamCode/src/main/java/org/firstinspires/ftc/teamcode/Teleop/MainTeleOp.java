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

    @Override
    public void init() {
        bot = new Bot(this);
//        Pose startPos = new Pose(0,0,0);
//        follower.setPose(startPos);follower.pose() = new Pose (0,0,0);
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

        follower.manual(
                -gamepad1.left_stick_y,
                -gamepad1.left_stick_x,
                -gamepad1.right_stick_x
        );

        follower.update();

        TelemetryPacket packet = new TelemetryPacket();

        //put all controller commands here
        //add any telemetry
        telemetry.addData("Robot X", follower.pose().x());
        telemetry.addData("Robot Y", follower.pose().y());
        telemetry.addData("Robot heading", Math.toDegrees(follower.pose().heading()));
        telemetry.addData("Distance to goal", bot.getDistanceToHive());

        telemetry.update();

    }
}
