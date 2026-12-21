package org.firstinspires.ftc.teamcode;

import android.content.SharedPreferences;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.Range;

public class Flywheel {
    public static final double TARGET_RPM = 1500.0;
    public static final double KS = 0.00185;
    private static final double GEAR_RATIO = 1.0;
    private DcMotorEx motor;
    private SharedPreferences gains;

    public void init(HardwareMap hwMap) {
        motor = hwMap.get(DcMotorEx.class, "flywheel");
        motor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        motor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        gains = hwMap.appContext.getSharedPreferences("flywheel_rpm_gains", 0);
        setMotorPower(0);
    }

    public void setMotorPower(double power) {
        motor.setPower(Range.clip(power, -1.0, 1.0));
    }

    public double getTicksPerSec() {
        return motor.getVelocity();
    }

    public double getRPM() {
        return getTicksPerSec() * 60.0 / motor.getMotorType().getTicksPerRev() / GEAR_RATIO;
    }

    public double savedKv() {
        return gains.getFloat("kv", 0);
    }

    public double savedKp() {
        return gains.getFloat("kp", 0);
    }

    public void saveKv(double kv) {
        gains.edit().putFloat("kv", (float) kv).apply();
    }

    public void saveKp(double kp) {
        gains.edit().putFloat("kp", (float) kp).apply();
    }

    public double runAtTarget(boolean enabled, double rpm, double kv, double kp) {
        double power = 0;
        if (enabled && kv > 0) {
            power = Range.clip(KS + kv * TARGET_RPM + kp * (TARGET_RPM - rpm), 0, 1);
        }
        setMotorPower(power);
        return power;
    }
}
