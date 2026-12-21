package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp(name = "Flywheel TeleOp", group = "Flywheel")
public class FlywheelTeleOp extends OpMode {
    private final Flywheel flywheel = new Flywheel();
    private double kV;
    private double kP;

    @Override
    public void init() {
        flywheel.init(hardwareMap);
        kV = flywheel.savedKv();
        kP = flywheel.savedKp();
        telemetry.addLine("Hold A to run. Release A to stop.");
    }

    @Override
    public void loop() {
        double rpm = flywheel.getRPM();
        double power = 0;
        if (gamepad1.a) {
            power = flywheel.runAtTarget(true, rpm, kV, kP);
        } else {
            flywheel.setMotorPower(0);
        }
        if (kV <= 0) telemetry.addLine("Run the kV tuner and save kV first.");
        telemetry.addData("Target RPM", Flywheel.TARGET_RPM);
        telemetry.addData("Measured RPM", "%.1f", rpm);
        telemetry.addData("Power", "%.3f", power);
        telemetry.addData("kV / kP", "%.6f / %.6f", kV, kP);
    }

    @Override
    public void stop() {
        flywheel.setMotorPower(0);
    }
}
