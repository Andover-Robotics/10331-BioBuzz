package org.firstinspires.ftc.teamcode.Auto;

import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.Teleop.Bot;
import org.firstinspires.ftc.teamcode.Teleop.Subsystems.Intake;
import org.firstinspires.ftc.teamcode.Teleop.Subsystems.Shooter;
import org.firstinspires.ftc.teamcode.pedro.Constants;
@Autonomous(name = "Auto Scrimmage Red")
public class AutoScrimmageRed extends OpMode {
        private Follower follower;
        public Bot bot;
        public Shooter shooter;
        public Intake intake;

        //-----------PATH_STATES----------
        public void setPathState (PathState newState)  {
                pathState=newState;
                actionTriggered=false;

        }
        private boolean actionTriggered = false;
        private ElapsedTime intakeTimer = new ElapsedTime();
        private ElapsedTime shooterTimer = new ElapsedTime();

        public enum PathState {
                TIP_1_PRELOAD,
                SHOOT_1,
                GARDEN,
                TIP_2_GARDEN,
                SHOOT_2,
                FLOWER,
                TIP_2_FLOWER,
                SHOOT_3,
                DRIVE_TO_PARK,
                IDLE

        }
        PathState pathState;



        //-------------SET_POSES---------------------
        private final PoseFactory poseFactory = PoseFactory.degrees();
        private final Pose start = poseFactory.of(56, 8, 90);
        private final Pose tip1preload = poseFactory.of(56.2457, 26.3285, 90);
        private final Pose gardenStart = poseFactory.of(56.2457, 26.3285, 90);
        private final Pose garden = poseFactory.of(9.2806, 9.1378, 270);
        private final Pose gardenControl1 = poseFactory.of(24.9496, 38.2405, 0);
        private final Pose tip2gardenStart = poseFactory.of(9.2806, 9.1378, 270);
        private final Pose tip2garden = poseFactory.of(57.8578, 113.5907, 270);
        private final Pose tip2gardenControl1 = poseFactory.of(20.8705, 67.1169, 0);
        private final Pose tip2gardenControl2 = poseFactory.of(28.399, 111.3496, 0);
        private final Pose flowerStart = poseFactory.of(57.8578, 113.5907, 270);
        private final Pose flower = poseFactory.of(47.0036, 129.6285, 90);
        private final Pose tip2flowerStart = poseFactory.of(47.0036, 129.6285, 90);
        private final Pose tip2flower = poseFactory.of(57.1332, 114.2234, 270);
        private final Pose parkStart = poseFactory.of(57.1332, 114.2234, 270);
        private final Pose park = poseFactory.of(9.5576, 106.1098, 0);


       //-------------BUILD_PATHS---------------------

        public Path tip1preload() {
            return Paths.line(start, tip1preload).linear(start, tip1preload);
        }

        public Path garden() {
            return Paths.curve(gardenStart, gardenControl1, garden).linear(gardenStart, garden);
        }

        public Path tip2garden() {
            return Paths.curve(tip2gardenStart, tip2gardenControl1, tip2gardenControl2, tip2garden).linear(tip2gardenStart, tip2garden);
        }

        public Path flower() {
            return Paths.line(flowerStart, flower).linear(flowerStart, flower);
        }

        public Path tip2flower() {
            return Paths.line(tip2flowerStart, tip2flower).linear(tip2flowerStart, tip2flower);
        }

        public Path park() {
            return Paths.line(parkStart, park).linear(parkStart, park);
        }


        //----------STATE_MACHINE_LOGIC-------------------
        public void statePathUpdate() {
                switch(pathState) {
                        case TIP_1_PRELOAD:
                                follower.follow(tip1preload());
                                setPathState(PathState.SHOOT_1);
                                break;
                        case SHOOT_1:
                                if (!follower.isBusy()) {
                                        if(!actionTriggered) {
                                                shooterTimer.reset();
                                                bot.autonomousShoot();
                                                actionTriggered=true;

                                        }
                                        if (shooterTimer.seconds()>4) {
                                                shooter.disable();
                                                intake.stopIntake();
                                                actionTriggered=false;
                                                setPathState(PathState.GARDEN);
                                        }
                                }
                                break;
                        case GARDEN:
                                if (!actionTriggered) {
                                        intakeTimer.reset();
                                        bot.autonomousIntake();
                                        follower.follow(garden());
                                        actionTriggered=true;
                                }
                                if (intakeTimer.seconds()>4 && !follower.isBusy()) {
                                        intake.stopIntake();
                                        actionTriggered =false;
                                        setPathState(PathState.TIP_2_GARDEN);
                                }
                                break;
                        case TIP_2_GARDEN:
                                follower.follow(tip2garden());
                                setPathState(PathState.SHOOT_2);
                                break;
                        case SHOOT_2:
                                if (!follower.isBusy()) {
                                        if (!actionTriggered) {
                                                shooterTimer.reset();
                                                bot.autonomousShoot();
                                                actionTriggered = true;
                                        }
                                        if (shooterTimer.seconds()>4) {
                                                shooter.disable();
                                                intake.stopIntake();
                                                actionTriggered=false;
                                                setPathState(PathState.FLOWER);
                                        }
                                }
                                break;
                        case FLOWER:
                                if (!actionTriggered) {
                                        bot.autonomousIntake();
                                        follower.follow(flower());
                                        actionTriggered = true;
                                }
                                if (!follower.isBusy()) {
                                        intakeTimer.reset();
                                        bot.autonomousDancingServo();
                                        if (intakeTimer.seconds()>6 && !follower.isBusy()) {
                                                intake.stopIntake();
                                                //stop dancing servo
                                                actionTriggered = false;
                                                setPathState(PathState.TIP_2_FLOWER);
                                        }
                        }
                                break;
                        case TIP_2_FLOWER:
                                follower.follow(tip2flower());
                                setPathState(PathState.SHOOT_3);
                                break;
                        case SHOOT_3:
                                if (!follower.isBusy()) {
                                        if(!actionTriggered){
                                                shooterTimer.reset();
                                                bot.autonomousShoot();
                                                actionTriggered = true;
                                        }
                                        if (shooterTimer.seconds()>4) {
                                                shooter.disable();
                                                intake.stopIntake();
                                                actionTriggered = false;
                                                setPathState(PathState.DRIVE_TO_PARK);
                                        }
                                }
                                break;
                        case DRIVE_TO_PARK:
                                follower.follow(park());
                                setPathState(PathState.IDLE);
                                break;
                        case IDLE:
                                break;
                }
        }

        private void updateTelemetry() {
                telemetry.addData("State", pathState);
                telemetry.addData("Action Triggered", actionTriggered);
                telemetry.addData("Follower Busy", follower.isBusy());
                telemetry.addData("Shooter Timer (s)", shooterTimer.seconds());
                telemetry.addData("Intake Timer (s)", intakeTimer.seconds());

                if (shooter != null) {
                        telemetry.addData("Shooter Speed OK", shooter.checkSpeed());
                }

                telemetry.update();
        }

        @Override
        public void init() {
                follower = Constants.create(hardwareMap);
                follower.setPose(start);
                pathState=PathState.TIP_1_PRELOAD;
                bot = new Bot(this);
                Bot.instance=bot;
                shooter = bot.shooter;
                intake = bot.intake;

        }

                
        @Override
        public void loop() {
                follower.update();
                statePathUpdate();

                shooter.periodic();
                if (shooter.checkSpeed() && shooter.isEnabled) {
                        intake.openGate();
                        intake.setPower(1);
                }
                updateTelemetry();


        }
}


