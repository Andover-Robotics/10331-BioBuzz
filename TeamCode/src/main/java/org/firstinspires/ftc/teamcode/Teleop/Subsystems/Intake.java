package org.firstinspires.ftc.teamcode.Teleop.Subsystems;

import static com.pedropathing.ivy.commands.Commands.instant;

import com.acmerobotics.dashboard.config.Config;
import com.arcrobotics.ftclib.hardware.motors.Motor;
import com.arcrobotics.ftclib.hardware.motors.MotorEx;
import com.pedropathing.ivy.commands.Commands;
import com.pedropathing.ivy.groups.Groups;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.Servo;
import com.pedropathing.ivy.*;
import com.pedropathing.ivy.commands.Commands.*;

import java.security.acl.Group;


@Config
public class Intake {
    //awesome intake stuff
    public final MotorEx intakeMotor;

    //Servo positions
    public static double flowerIntakePos = 0.75;
    public static double raisedPos = 0.2;
    public static double closeGatePos =0.73; // was 0.73
    public static double openGatePos = 0.49; //0.49

    public static double power;
    //this robot is going to dance ehehehehehe
    public Servo flowerServo;
    public Servo gate;
    public Intake (OpMode opMode){
        intakeMotor = new MotorEx(opMode.hardwareMap, "intake", Motor.GoBILDA.BARE);
        //dancingServo = opMode.hardwareMap.servo.get("dancingServo");
        gate = opMode.hardwareMap.servo.get("gate");
        flowerServo = opMode.hardwareMap.servo.get("flower");

    }
    //tune these positions later
//    public void raiseTheRoof() {dancingServo.setPosition(0);}
//
//    public void limbo(){dancingServo.setPosition(0);}
//    public void getOnTheDanceFloor(){dancingServo.setPosition(0);}
    public void openGate() {gate.setPosition(openGatePos);}
    public void closeGate() {gate.setPosition(closeGatePos);}


    public void setPower(double power){intakeMotor.set(power);}

    public void reverseIntake(double power){intakeMotor.set(-power);}

    public void startIntake(){intakeMotor.set(-0.7);}

    public void stopIntake(){intakeMotor.set(0);}

    public void lowerFlowerIntake(){flowerServo.setPosition(flowerIntakePos);}
    public void raiseFlowerIntake(){flowerServo.setPosition(raisedPos);}


    //??? how do commands work????
//    public Command closeGateCommand() {
//        Groups.sequential()
//        return instant(() -> gate.setPosition(closeGatePos));
//    }
////    public Command openGate() {
//        return instant(() -> gate.setPosition(openGatePos));
//    }
//
//    public Command stopIntake(){
//        return instant(() -> intakeMotor.set(0));
//    }
//
//    public Command reverseIntake(double power){
//        return instant(() -> intakeMotor.set(-power));
//    }


}
