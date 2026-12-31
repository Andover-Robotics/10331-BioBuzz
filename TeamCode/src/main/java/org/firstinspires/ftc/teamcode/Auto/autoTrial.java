//package org.firstinspires.ftc.teamcode.Auto;
//
//import com.pedropathing.api.Paths;
//
//import com.pedropathing.api.PoseFactory;
//import com.pedropathing.follower.Follower;
//import com.pedropathing.math.Pose;
//import com.pedropathing.paths.Path;
//import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
//import com.qualcomm.robotcore.eventloop.opmode.OpMode;
//import com.qualcomm.robotcore.util.ElapsedTime;
//
//import org.firstinspires.ftc.teamcode.Teleop.Bot;
//import org.firstinspires.ftc.teamcode.Teleop.Subsystems.Intake;
//import org.firstinspires.ftc.teamcode.Teleop.Subsystems.Shooter;
//import org.firstinspires.ftc.teamcode.pedro.Constants;
//@Autonomous(name = "Red Ranking Point")
//public class autoTrial extends OpMode {
//    private Follower follower;
//    public Bot bot;
//    public Shooter shooter;
//    public Intake intake;
//
//    //-----------PATH_STATES----------
//    public void setPathState (PathState newState)  {
//        pathState=newState;
//        actionTriggered=false;
//
//    }
//    private boolean actionTriggered = false;
//    private ElapsedTime intakeTimer = new ElapsedTime();
//    private ElapsedTime shooterTimer = new ElapsedTime();
//
//    public enum PathState {
//        DRIVE_TO_PARK,
//
//        INTAKE_TEST,
//        SHOOTER_TEST,
//        IDLE
//
//
//
//    }
//    PathState pathState;
//
//
//
//    //-------------SET_POSES---------------------
//    private final PoseFactory poseFactory = PoseFactory.degrees();
//    private final Pose start = poseFactory.of(8.6987, 71.1393, 0);
//    private final Pose path1 = poseFactory.of(11.1435, 107.8555, 0);
//
//    //-------------BUILD_PATHS---------------------
//
//    public Path drive_to_park() {
//        return Paths.line(start, path1).linear(start, path1);
//    }
//
//
//    //----------STATE_MACHINE_LOGIC-------------------
//    public void statePathUpdate() {
//        switch(pathState) {
//            case DRIVE_TO_PARK:
//                follower.follow(drive_to_park());
//                setPathState(PathState.INTAKE_TEST);
//                break;
//            case  INTAKE_TEST:
//                if (!follower.isBusy()) {
//                    if (!actionTriggered) {
//                        intakeTimer.reset();
//                        bot.autonomousIntake();
//                        actionTriggered = true;
//                    }
//                }
//                if (intakeTimer.seconds()>4 && !follower.isBusy()) {
//                    intake.stopIntake();
//                    actionTriggered =false;
//                    setPathState(PathState.SHOOTER_TEST);
//                }
//                break;
//            case SHOOTER_TEST:
//                if (!actionTriggered) {
//                    shooterTimer.reset();
//                    bot.autonomousShoot();
//                    actionTriggered = true;
//                }
//                if (shooterTimer.seconds()>4) {
//                    shooter.disable();
//                    intake.stopIntake();
//                    actionTriggered=false;
//                    setPathState(PathState.IDLE);
//                }
//                break;
//            case IDLE:
//                break;
//
//        }
//    }
//
//    private void updateTelemetry() {
//        telemetry.addData("State", pathState);
//        telemetry.addData("Action Triggered", actionTriggered);
//        telemetry.addData("Follower Busy", follower.isBusy());
//        telemetry.addData("Shooter Timer (s)", shooterTimer.seconds());
//        telemetry.addData("Intake Timer (s)", intakeTimer.seconds());
//
//        if (shooter != null) {
//            telemetry.addData("Shooter Speed OK", shooter.checkSpeed());
//        }
//
//        telemetry.update();
//    }
//
//    @Override
//    public void init() {
//        follower = Constants.create(hardwareMap);
//        follower.setPose(start);
//        pathState=PathState.DRIVE_TO_PARK;
//        bot = new Bot(this);
//        Bot.instance=bot;
//        shooter = bot.shooter;
//        intake = bot.intake;
//
//    }
//
//
//    @Override
//    public void loop() {
//        follower.update();
//        statePathUpdate();
//
//        shooter.periodic();
//        if (shooter.checkSpeed() && shooter.isEnabled) {
//            intake.openGate();
//            intake.setPower(1);
//        }
//        updateTelemetry();
//
//
//    }
//}
//
//
//
