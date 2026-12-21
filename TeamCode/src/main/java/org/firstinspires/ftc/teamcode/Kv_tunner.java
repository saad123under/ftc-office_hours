package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp(name = "Flywheel kV Tuner", group = "Flywheel")
public class Kv_tunner extends OpMode {
    private static final double[] STEPS = {0.000001, 0.00001, 0.0001, 0.001, 0.01};
    private final Flywheel flywheel = new Flywheel();
    private int stepIndex = 1;
    private double kV;

    @Override
    public void init() {
        flywheel.init(hardwareMap);
        kV = flywheel.savedKv();
        telemetry.addLine("Hold A to run. D-pad adjusts gain and step. X saves.");
    }

    @Override
    public void loop() {
        if (gamepad1.dpadRightWasPressed()) stepIndex = Math.min(STEPS.length - 1, stepIndex + 1);
        if (gamepad1.dpadLeftWasPressed()) stepIndex = Math.max(0, stepIndex - 1);
        double step = STEPS[stepIndex];
        if (gamepad1.dpadUpWasPressed()) kV += step;
        if (gamepad1.dpadDownWasPressed()) kV = Math.max(0, kV - step);
        if (gamepad1.xWasPressed()) flywheel.saveKv(kV);

        double rpm = flywheel.getRPM();
        double power = flywheel.runAtTarget(gamepad1.a, rpm, kV, 0);
        telemetry.addData("kV", "%.6f", kV);
        telemetry.addData("Saved kV", "%.6f", flywheel.savedKv());
        telemetry.addData("Step", "%.6f", step);
        telemetry.addData("Target RPM", Flywheel.TARGET_RPM);
        telemetry.addData("Measured RPM", "%.1f", rpm);
        telemetry.addData("Error RPM", "%.1f", Flywheel.TARGET_RPM - rpm);
        telemetry.addData("Power", "%.3f", power);
    }

    @Override
    public void stop() {
        flywheel.setMotorPower(0);
    }
}
