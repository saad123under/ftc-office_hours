package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp(name = "Flywheel kP Tuner", group = "Flywheel")
public class kP_tunner extends OpMode {
    private static final double[] STEPS = {0.000001, 0.00001, 0.0001, 0.001, 0.01};
    private final Flywheel flywheel = new Flywheel();
    private int stepIndex = 1;
    private double kP;
    private double kV;

    @Override
    public void init() {
        flywheel.init(hardwareMap);
        kP = flywheel.savedKp();
        kV = flywheel.savedKv();
        telemetry.addLine("Hold A to run. D-pad adjusts gain and step. X saves.");
    }

    @Override
    public void loop() {
        if (gamepad1.dpadRightWasPressed()) stepIndex = Math.min(STEPS.length - 1, stepIndex + 1);
        if (gamepad1.dpadLeftWasPressed()) stepIndex = Math.max(0, stepIndex - 1);
        double step = STEPS[stepIndex];
        if (gamepad1.dpadUpWasPressed()) kP += step;
        if (gamepad1.dpadDownWasPressed()) kP = Math.max(0, kP - step);
        if (gamepad1.xWasPressed()) flywheel.saveKp(kP);

        double rpm = flywheel.getRPM();
        double power = flywheel.runAtTarget(gamepad1.a, rpm, kV, kP);
        if (kV <= 0) telemetry.addLine("Run the kV tuner and save kV first.");




        telemetry.addData("kP", "%.6f", kP);
        telemetry.addData("Saved kP", "%.6f", flywheel.savedKp());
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
