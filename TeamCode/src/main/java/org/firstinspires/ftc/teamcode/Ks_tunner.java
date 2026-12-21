package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Flywheel;

@TeleOp
public class Ks_tunner extends OpMode {
    Flywheel flywheel = new Flywheel();
    double[] increments = {0.000001, 0.00001, 0.0001, 0.001, 0.01} ;
    int incrementsID = 4;

    public double Ks = 0.00185 ;

    @Override
    public void init() {
        flywheel.init(hardwareMap);
    }

    @Override
    public void loop() {

        if(gamepad1.dpadRightWasPressed() && incrementsID < 4){
            incrementsID++;
        } else if (gamepad1.dpadLeftWasPressed() && incrementsID > 0) {
            incrementsID--;
        }
        double incrémentActuel = increments[incrementsID];

        if(gamepad1.dpadUpWasPressed()) { Ks += incrémentActuel;}
        if(gamepad1.dpadDownWasPressed()) {Ks -= incrémentActuel;}


        flywheel.setMotorPower(Ks);

        telemetry.addData("ks","%.6f",Ks);
        telemetry.addData("RPm",flywheel.getRPM());

    }
}
