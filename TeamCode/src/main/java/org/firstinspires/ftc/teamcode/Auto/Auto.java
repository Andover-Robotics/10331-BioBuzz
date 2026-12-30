//package org.firstinspires.ftc.teamcode.Auto;
//import static com.pedropathing.api.Paths.*;
//import com.pedropathing.api.Paths;
//
//import com.pedropathing.api.PoseFactory;
//import com.pedropathing.follower.Follower;
//import com.pedropathing.math.Pose;
//import com.pedropathing.paths.Path;
//import com.qualcomm.robotcore.eventloop.opmode.OpMode;
//import com.qualcomm.robotcore.util.ElapsedTime;
//
//import org.firstinspires.ftc.teamcode.Teleop.Bot;
//import org.firstinspires.ftc.teamcode.pedro.Constants;
//
//public class Auto extends OpMode {
//    private Follower follower;
//    private Bot robot;
//    public void setPathState(PathState newState) {
//        pathState=newState;
//        actionTriggered=false;
//    }
//    private boolean actionTriggered = false;
//    private ElapsedTime intakeTimer = new ElapsedTime();
//    private ElapsedTime shooterTimer = new ElapsedTime();
//
//    public enum PathState {
//        DRIVE_TO_SHOOT_1,
//        SHOOT_1,
//        DRIVE_TO_FLOWER_1,
//        INTAKE_FLOWER_1,
//        DRIVE_TO_SHOOT_2,
//        SHOOT_2,
//        DRIVE_TO_FLOWER_2,
//        INTAKE_FLOWER_2,
//        DRIVE_TO_SHOOT_3,
//        SHOOT_3,
//        DRIVE_TO_PARK,
//        IDLE
//
//    }
//    PathState pathState;
////POSES
//    private final PoseFactory poseFactory = PoseFactory.degrees();
//    private final Pose start = poseFactory.of(58.2322, 8.2126, 90);
//    private final Pose shootPos1 = poseFactory.of(58.1924, 19.0872, 90);
//    private final Pose flowerWXYZ1Start = poseFactory.of(58.1924, 19.0872, 90);
//    private final Pose flowerWXYZ1 = poseFactory.of(12.2225, 47.225, 190);
//    private final Pose shootPos2Start = poseFactory.of(12.2225, 47.225, 180);
//    private final Pose shootPos2 = poseFactory.of(55.9656, 115.6805, 270);
//    private final Pose shootPos2Control1 = poseFactory.of(23.1926, 100.6847, 0);
//    private final Pose flowerWXYZ2Start = poseFactory.of(55.9656, 115.6805, 270);
//    private final Pose flowerWXYZ2 = poseFactory.of(47.6899, 129.5378, 90);
//    private final Pose shootPos3Start = poseFactory.of(47.6899, 129.5378, 90);
//    private final Pose shootPos3 = poseFactory.of(56.4709, 115.88, 270);
//    private final Pose parkPosStart = poseFactory.of(56.4709, 115.88, 270);
//    private final Pose parkPos = poseFactory.of(8.0164, 106.1102, 0);
////PATH BUILDERS
//    public Path shootPos1() {
//        return Paths.line(start, shootPos1).linear(start, shootPos1);
//    }
//
//    //TODO shoot here
//
//    public Path flowerWXYZ1() {
//        return Paths.line(flowerWXYZ1Start, flowerWXYZ1).linear(flowerWXYZ1Start, flowerWXYZ1);
//    }
//    //TODO Intake here
//
//
//    public Path shootPos2() {
//        return Paths.curve(shootPos2Start, shootPos2Control1, shootPos2).linear(shootPos2Start, shootPos2);
//    }
//    //TODO Shoot here
//
//    public Path flowerWXYZ2() {
//        return Paths.line(flowerWXYZ2Start, flowerWXYZ2).linear(flowerWXYZ2Start, flowerWXYZ2);
//    }
//    //TODO Intake here
//
//    public Path shootPos3() {
//        return Paths.line(shootPos3Start, shootPos3).linear(shootPos3Start, shootPos3);
//    }
//    //TODO Shoot here
//
//    public Path parkPos() {
//        return Paths.line(parkPosStart, parkPos).linear(parkPosStart, parkPos);
//    }
////STATE MACHINE LOGIC
//    public void statePathUpdate() {
//        switch (pathState) {
//            case DRIVE_TO_SHOOT_1:
//                follower.follow(shootPos1());
//                setPathState(PathState.SHOOT_1);
//                break;
//            case SHOOT_1:
//                if (!follower.isBusy()) {
//                    if (!actionTriggered) {
//                        Bot.instance.startShooter(3000);
//                        actionTriggered = true;
//                        shooterTimer.reset();
//                    }else if (Bot.instance.isShooterAtSpeed() || shooterTimer.seconds()>2.0){
//                        Bot.instance.intake.openGate();
//                        Bot.instance.stopShooter();
//                        setPathState(PathState.DRIVE_TO_FLOWER_1);
//                    }
//                }
//                break;
//            case DRIVE_TO_FLOWER_1:
//                follower.follow(flowerWXYZ1());
//                setPathState(PathState.INTAKE_FLOWER_1);
//                break;
//            case INTAKE_FLOWER_1:
//                if (!follower.isBusy()) {
//                    if(!actionTriggered) {
//                        Bot.instance.intake.closeGate();
//                        //Bot.instance.intake.raiseWXYZ();
//                        Bot.instance.intake.setPower(1.0);
//                        intakeTimer.reset();
//                        actionTriggered = true;
//                    } else if (intakeTimer.seconds() > 2.0) {
//                        Bot.instance.intake.setPower(0);
//                        //Bot.instance.intake.lowerWXYZ();
//                        setPathState(PathState.DRIVE_TO_SHOOT_2);
//                    }
//                }
//                break;
//            case DRIVE_TO_SHOOT_2:
//                follower.follow(shootPos2());
//                setPathState(PathState.SHOOT_2);
//                break;
//            case SHOOT_2:
//                if (!follower.isBusy()) {
//                    if (!actionTriggered) {
//                        Bot.instance.startShooter(3000);
//                        actionTriggered = true;
//                        shooterTimer.reset();
//                    } else if (Bot.instance.isShooterAtSpeed()||shooterTimer.seconds()>2.0) {
//                        Bot.instance.intake.openGate();
//                        Bot.instance.stopShooter();
//                        setPathState(PathState.DRIVE_TO_FLOWER_2);
//                    }
//                }
//                break;
//            case DRIVE_TO_FLOWER_2:
//                follower.follow(flowerWXYZ2());
//                setPathState(PathState.INTAKE_FLOWER_2);
//                break;
//            case INTAKE_FLOWER_2:
//                if (!follower.isBusy()) {
//                    if (!actionTriggered) {
//                        Bot.instance.intake.closeGate();
//                        Bot.instance.intake.setPower(1.0);
//                        intakeTimer.reset();
//                        actionTriggered = true;
//                    } else if (intakeTimer.seconds() > 2.0) {
//                        Bot.instance.intake.setPower(0);
//                        setPathState(PathState.DRIVE_TO_SHOOT_3);
//                    }
//                }
//                break;
//            case DRIVE_TO_SHOOT_3:
//                follower.follow(shootPos3());
//                setPathState(PathState.SHOOT_3);
//                break;
//            case SHOOT_3:
//                if (!follower.isBusy()) {
//                    if (!actionTriggered) {
//                        Bot.instance.startShooter(3000);
//                        actionTriggered = true;
//                        shooterTimer.reset();
//                    } else if (Bot.instance.isShooterAtSpeed() || shooterTimer.seconds()>2.0) {
//                        Bot.instance.intake.openGate();
//                        Bot.instance.stopShooter();
//                        setPathState(PathState.DRIVE_TO_PARK);
//                    }
//                }
//                break;
//            case DRIVE_TO_PARK:
//                follower.follow(parkPos());
//                setPathState(PathState.IDLE);
//                break;
//            case IDLE:
//                break;
//        }
//    }
//
//
//
//    @Override
//    public void init() {
//        follower = Constants.create(hardwareMap);
//        robot = new Bot(this); // Initializes Bot, Shooter, and Intake
//        pathState = PathState.DRIVE_TO_SHOOT_1;
//        follower.setPose(start);
//    }
//
//    @Override
//    public void loop() {
//
//        follower.update();
//        Bot.update(); // Keeps shooter PID loop active
//        statePathUpdate();
//
//        telemetry.addData("Path State", pathState);
//        telemetry.addData("Shooter RPM", robot.shooter.getRPM());
//        telemetry.addData("X", follower.pose().x());
//        telemetry.addData("Y", follower.pose().y());
//        telemetry.update();
//
//    }
//}
//
//
