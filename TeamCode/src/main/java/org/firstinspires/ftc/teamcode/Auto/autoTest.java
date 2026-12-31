package org.firstinspires.ftc.teamcode.Auto;

import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.Teleop.Bot;
import org.firstinspires.ftc.teamcode.Teleop.Subsystems.Intake;
import org.firstinspires.ftc.teamcode.Teleop.Subsystems.Shooter;
import org.firstinspires.ftc.teamcode.pedro.Constants;

import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

@Autonomous(name = "Red Ranking Point")
public class autoTest extends OpMode {
    private Follower follower;
    public Bot bot;
    public Shooter shooter;
    public Intake intake;

    //-------------SET_POSES---------------------
    private final PoseFactory poseFactory = PoseFactory.degrees();
    private final Pose start = poseFactory.of(8.6987, 71.1393, 0);
    private final Pose path1 = poseFactory.of(11.1435, 107.8555, 0);

    //-------------BUILD_PATHS---------------------
    public Path drive_to_park() {
        return Paths.line(start, path1).linear(start, path1);
    }

    //-------------COMMANDS---------------------
    private Command intakeStep() {
        long[] startNanos = new long[1];
        return Command.build()
                .setStart(() -> {
                    startNanos[0] = System.nanoTime();
                    bot.autonomousIntake();
                })
                .setExecute(() -> {
                    // Runs while waiting for the 4-second intake window
                })
                .setDone(() -> (System.nanoTime() - startNanos[0]) >= 4_000_000_000L)
                .setEnd(interrupted -> intake.stopIntake());
    }

    private Command shooterStep() {
        long[] startNanos = new long[1];
        return Command.build()
                .setStart(() -> {
                    startNanos[0] = System.nanoTime();
                    bot.autonomousShoot();
                })
                .setExecute(() -> {
                    // Runs while waiting for the 4-second shooter window
                })
                .setDone(() -> (System.nanoTime() - startNanos[0]) >= 4_000_000_000L)
                .setEnd(interrupted -> {
                    shooter.disable();
                    intake.stopIntake();
                });
    }

    private Command autoRoutine() {
        return sequential(
                follow(follower, drive_to_park()),
                intakeStep(),
                shooterStep()
        );
    }

    private void updateTelemetry() {
        telemetry.addData("Pose", follower.pose());
        telemetry.addData("Following", follower.following());
        telemetry.addData("Follower Busy", follower.isBusy());

        if (shooter != null) {
            telemetry.addData("Shooter Speed OK", shooter.checkSpeed());
        }

        telemetry.update();
    }

    @Override
    public void init() {
        Scheduler.reset();
        follower = Constants.create(hardwareMap);
        follower.setPose(start);
        follower.update();

        bot = new Bot(this);
        Bot.instance = bot;
        shooter = bot.shooter;
        intake = bot.intake;
    }

    @Override
    public void start() {
        schedule(autoRoutine());
    }

    @Override
    public void loop() {
        follower.update();
        Scheduler.execute();

        shooter.periodic();
        if (shooter.checkSpeed() && shooter.isEnabled) {
            intake.openGate();
            intake.setPower(1);
        }

        updateTelemetry();
    }
}