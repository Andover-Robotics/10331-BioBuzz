package org.firstinspires.ftc.teamcode.Teleop;

import com.acmerobotics.dashboard.config.Config;
import com.arcrobotics.ftclib.command.Command;
import com.arcrobotics.ftclib.command.InstantCommand;
import com.arcrobotics.ftclib.command.SequentialCommandGroup;
import com.arcrobotics.ftclib.drivebase.MecanumDrive;
import com.arcrobotics.ftclib.geometry.Pose2d;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.Teleop.Subsystems.Intake;
import org.firstinspires.ftc.teamcode.Teleop.Subsystems.PIDController;
import org.firstinspires.ftc.teamcode.Teleop.Subsystems.Shooter;
import org.firstinspires.ftc.teamcode.pedro.Constants;

@Config
public class Bot {
    //add all parts of bot here
    public static Bot instance;
    public OpMode opMode;
    public Shooter shooter;
    public Intake intake;
    public Follower follower;

    public boolean isIntake,isShooting, isGateOpen, isFlowerIntakePos;
    public static double intakePower = 1;

    //alliance boolean
    public boolean isRed;

    private static final double incr_decr_RPM = 50;
    //poses
    public static Pose startPos = new Pose(83,9,Math.toRadians(90));
    public static final double hivePoseX = 84;
    public static final double hivePoseY = 70;

    //shooter components for regression, values are arbitrary change later
    public static double[] shooterComponents = {
            0,00005,
            0,0002
    };


    public Bot(OpMode opMode){
        this.opMode = opMode;
        this.shooter = new Shooter(opMode);
        this.intake = new Intake(opMode);
    }

    //change poses based on alliance
    public void updatePoses(){
        if (isRed){
            startPos = new Pose(0,0,0);
        } else {
            startPos = new Pose(0,0,0);
        }
    }
    public void switchAlliance(){
        isRed = !isRed;
        updatePoses();
    }



    public void teleOpIntake(){
        if (!isIntake){
            intake.setPower(intakePower);
            isIntake = true;
        } else {
            intake.setPower(0);
            isIntake = false;
        }
    }

    public void reverseIntake(){
        if (!isIntake){
            intake.setPower(-intakePower);
            isIntake = true;
        } else {
            intake.setPower(0);
            isIntake = false;
        }
    }

    public void gateAction(){
        if (!isGateOpen) {
            intake.openGate();
            isGateOpen = true;
        }else {
            intake.closeGate();
            isGateOpen = true;
        }
    }

    public void flowerAction(){
        if (!isFlowerIntakePos) {
            intake.lowerFlowerIntake();
            isFlowerIntakePos = true;
        }else {
            intake.raiseFlowerIntake();
            isFlowerIntakePos = true;
        }
    }


    public void teleOpShoot(){
        if (!isShooting){
            shooter.enable();
            isShooting = true;
        } else {
            shooter.disable();
            isShooting = false;
        }
    }

    public void teleOpPrep(){
        intake.closeGate();
        shooter.isPeriodic = true;

    }
    public double getDistanceToHive(){
        double robotX = follower.pose().x();
        double robotY = follower.pose().y();
        return Math.hypot(hivePoseX - robotX, hivePoseY - robotY);
    }

    public static double regressionRPM(double dist){
        //some equation smt like this depending on regression polynomial
        double shooterAComponent = shooterComponents[0] + Math.pow(dist,4);
        double regressionRPM = shooterAComponent + 50; //placeholder
        return regressionRPM;
    }

    //----------------AUTONOMOUS------------

    public void autonomousShoot() {
        //intake motors are running in the background
        //spin up shooter motors
        shooter.setTargetRPM(3000);
        shooter.enable();
    }

    public void autonomousIntake() {
        intake.closeGate();
        intake.setPower(1);
    }

    public void autonomousDancingServo() {
        //WXYZ needs to be set up
    }







    /*public static void update() {
        Bot.instance.shooter.periodic();
    }


    public void startShooter(double targetRPM) {
        shooter.enable();
        shooter.setTargetRPM(targetRPM);
    }
    public void stopShooter() {
        shooter.disable();
    }
    public boolean isShooterAtSpeed() {
        return shooter.checkSpeed();
    }*/

}
