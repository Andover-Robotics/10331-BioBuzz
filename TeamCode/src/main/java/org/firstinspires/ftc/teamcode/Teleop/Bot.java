package org.firstinspires.ftc.teamcode.Teleop;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.Teleop.Subsystems.Intake;
import org.firstinspires.ftc.teamcode.Teleop.Subsystems.PIDController;
import org.firstinspires.ftc.teamcode.Teleop.Subsystems.Shooter;

public class Bot {
    //add all parts of bot here
    public static Bot instance;
    public OpMode opMode;
    public Shooter shooter;
    public Intake intake;


    public PIDController pidController;

    public static double sleeptime;
    public Bot(OpMode opMode){
        this.opMode = opMode;
        this.shooter = new Shooter(opMode);
        this.intake = new Intake(opMode);


    }

    public void teleOpIntake(){
        //intake.closeGate();
        intake.setPower(1);
    }


    public void teleOpShoot(){
        //standard shooting for teleop
    }

    public void teleOpIntakeFromFlower(){
        //intaking from the flower with the dancer mechanism
    }

    public void teleOpPrep(){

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
