package org.firstinspires.ftc.teamcode.Auto;
import static com.pedropathing.api.Paths.*;
import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import java.util.Observer;
@Autonomous(name = "Telemetry Test")
public class AutoScrimmageBlue extends OpMode {
    private Follower follower;

    @Override
    public void init() {

    }
//ff    qwwqdqdewfdvge

    @Override
    public void loop() {
        follower.update();

        telemetry.addData("X", follower.pose().x());
        telemetry.addData("Y", follower.pose().y());
        telemetry.addData("Heading (deg)", Math.toDegrees(follower.pose().heading()));
        telemetry.addData("Is Busy", follower.isBusy());
        telemetry.update();
    }
}

