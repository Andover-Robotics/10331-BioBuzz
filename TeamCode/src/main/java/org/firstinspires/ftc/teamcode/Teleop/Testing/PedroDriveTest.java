package org.firstinspires.ftc.teamcode.Teleop.Testing;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.pedro.Constants;

@TeleOp (name = "PedroDriveTest")
public class PedroDriveTest extends OpMode {

    private Follower follower;
    //GamepadEx gp1;

    @Override
    public void init() {
        telemetry = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());
        follower = Constants.create(hardwareMap);
        //gp1 = new GamepadEx(gamepad1);
        telemetry.addLine("Init done, ready for drive test");

        telemetry.update();
    }



    @Override
    public void loop() {
        //gp1.readButtons();
        follower.manual(
                -gamepad1.left_stick_y,
                -gamepad1.left_stick_x,
                -gamepad1.right_stick_x
        );

        follower.update();

        telemetry.addData("Joystick Left Y", gamepad1.left_stick_y);
        telemetry.addData("Joystick Left X", gamepad1.left_stick_x);
        telemetry.addData("Joystick Right Y", gamepad1.right_stick_y);
        telemetry.addData("Joystick Right X", gamepad1.right_stick_x);

        telemetry.addData("FL Power", hardwareMap.dcMotor.get("fl").getPower());
        telemetry.addData("FR Power", hardwareMap.dcMotor.get("fr").getPower());
        telemetry.addData("BR Power", hardwareMap.dcMotor.get("br").getPower());
        telemetry.addData("BL Power", hardwareMap.dcMotor.get("bl").getPower());


        telemetry.addData("x", follower.pose().x());
        telemetry.addData("y", follower.pose().y());
        telemetry.addData("heading", follower.pose().heading());

        telemetry.update();


    }
}
