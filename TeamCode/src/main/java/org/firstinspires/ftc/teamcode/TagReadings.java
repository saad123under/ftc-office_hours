package org.firstinspires.ftc.teamcode;

import org.firstinspires.ftc.vision.apriltag.AprilTagClusterDetection;
import org.firstinspires.ftc.vision.apriltag.AprilTagClusterMetadata;
import org.firstinspires.ftc.vision.apriltag.AprilTagDetection;
import org.firstinspires.ftc.vision.apriltag.AprilTagGameDatabase;
import org.firstinspires.ftc.vision.apriltag.AprilTagLibrary;
import java.util.Collections;
import java.util.List;

public final class TagReadings {
    // Member 30 selects the entire BIOBUZZ RED SCORING cluster (IDs 30-33).
    static final AprilTagClusterMetadata TARGET =
            AprilTagGameDatabase.getBioBuzzTagLibrary().lookupCluster(30);
    static final AprilTagLibrary LIBRARY =
            new AprilTagLibrary.Builder().addCluster(TARGET).build();
    static final TagReadings EMPTY = new TagReadings(Collections.emptyList());

    private final AprilTagClusterDetection cluster;

    TagReadings(List<AprilTagDetection> detections) {
        for (AprilTagDetection detection : detections) {
            if (detection instanceof AprilTagClusterDetection) {
                AprilTagClusterDetection group = (AprilTagClusterDetection) detection;
                if (group.metadata != null && TARGET.name.equals(group.metadata.name)) {
                    cluster = group;
                    return;
                }
            }
        }
        cluster = null;
    }

    /** Returns the combined detection, or null if the target is absent. */
    public AprilTagClusterDetection getCluster() {
        return cluster;
    }
}
