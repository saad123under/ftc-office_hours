package org.firstinspires.ftc.teamcode.saad;

import com.qualcomm.robotcore.hardware.HardwareMap;
import org.firstinspires.ftc.robotcore.external.hardware.camera.WebcamName;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.teamcode.TagReadings;
import org.firstinspires.ftc.vision.VisionPortal;

import org.firstinspires.ftc.vision.apriltag.AprilTagProcessor;

/** Opens a configured USB webcam asynchronously. Use try-with-resources in a LinearOpMode. */
public final class camera implements AutoCloseable {
    private final VisionPortal portal;
    private final AprilTagProcessor tags;

    public camera(HardwareMap hardwareMap) {
        this(hardwareMap, "Webcam 1");
    }

    public camera(HardwareMap hardwareMap, String webcamName) {
        WebcamName webcam = hardwareMap.get(WebcamName.class, webcamName);
        tags = new AprilTagProcessor.Builder()
                .setTagLibrary(TagReadings.LIBRARY)
                .setOutputUnits(DistanceUnit.CM, AngleUnit.DEGREES)
                .build();
        portal = new VisionPortal.Builder()
                .setCamera(webcam)
                .addProcessor(tags)
                .build();
    }

    /** Call once per loop. The latest processed frame can repeat between calls. */
    public TagReadings update() {
        return isStreaming() ? new TagReadings(tags.getDetections()) : TagReadings.EMPTY;
    }

    public VisionPortal.CameraState getState() {
        return portal.getCameraState();
    }

    public boolean isStreaming() {
        return getState() == VisionPortal.CameraState.STREAMING;
    }

    public double getFps() {
        return portal.getFps();
    }

    public void stopStreaming() {
        portal.stopStreaming();
    }

    public void resumeStreaming() {
        portal.resumeStreaming();
    }

    @Override
    public void close() {
        portal.close();
    }
}
