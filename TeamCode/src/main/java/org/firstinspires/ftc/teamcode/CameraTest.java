package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.saad.camera;
import org.firstinspires.ftc.vision.apriltag.AprilTagClusterDetection;
import org.firstinspires.ftc.vision.apriltag.AprilTagPoseFtc;

@TeleOp(name = "Camera Test", group = "Diagnostics")

public class CameraTest extends LinearOpMode {

    @Override
    public void runOpMode() {
        try (camera webcam = new camera(hardwareMap)) {
            while (opModeInInit() || opModeIsActive()) {
                AprilTagClusterDetection target = webcam.update().getCluster();
                telemetry.addData("Camera", webcam.getState());
                telemetry.addData("FPS", "%.1f", webcam.getFps());
                telemetry.addData("Target", TagReadings.TARGET.name);
                if (target == null) {
                    telemetry.addLine("Target not visible");
                } else {
                    telemetry.addData("Tags found", "%d%%", target.percentClusterFound);
                    showPose(target.ftcPose);
                }
                telemetry.update();
                sleep(50);
            }
        }
    }

    private void showPose(AprilTagPoseFtc pose) {
        if (pose == null) {
            telemetry.addLine("Pose unavailable");
            return;
        }
        telemetry.addLine(String.format("Range %.1f in | Bearing %.1f deg | Yaw %.1f deg",
                pose.range, pose.bearing, pose.yaw));
    }
}

