package org.firstinspires.ftc.teamcode;
import static com.pedropathing.api.Paths.*;
import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;

public class AutoPaths {

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose buzz = poseFactory.of(56, 9.3101, 90);
    private final Pose point1 = poseFactory.of(55.9442, 14.5696, 90);
    private final Pose path1Start = poseFactory.of(55.9442, 14.5696, 90);
    private final Pose path1 = poseFactory.of(10.3256, 23.2323, 270);
    private final Pose path1Control1 = poseFactory.of(45, 43.6638, 0);
    private final Pose point3 = poseFactory.of(10.2547, 9.447, -90.2946);
    private final Pose point4Start = poseFactory.of(10.2547, 9.447, 270);
    private final Pose point4 = poseFactory.of(31.0225, 30.5909, 270);
    private final Pose point5Start = poseFactory.of(31.0225, 30.5909, 270);
    private final Pose point5 = poseFactory.of(33.4446, 119.7429, 90);
    private final Pose point6Start = poseFactory.of(33.4446, 119.7429, 90);
    private final Pose point6 = poseFactory.of(46.2497, 127.0853, 90);
    private final Pose point7Start = poseFactory.of(46.2497, 127.0853, 90);
    private final Pose point7 = poseFactory.of(46.4846, 117.9794, 90);
    private final Pose point8Start = poseFactory.of(46.4846, 117.9794, 90);
    private final Pose point8 = poseFactory.of(25.2326, 47.3866, 180);
    private final Pose point8Control1 = poseFactory.of(22.0712, 94.5315, 0);
    private final Pose point9Start = poseFactory.of(25.2326, 47.3866, 180);
    private final Pose point9 = poseFactory.of(13.8919, 46.978, 180);
    private final Pose point10Start = poseFactory.of(13.8919, 46.978, 180);
    private final Pose point10 = poseFactory.of(55.5653, 15.686, 90);
    private final Pose point11Start = poseFactory.of(55.5653, 15.686, 90);
    private final Pose point11 = poseFactory.of(13.1497, 93.3299, 90);
    private final Pose point11Control1 = poseFactory.of(21.6571, 46.9822, 0);

    public Path path1() {
        return Paths.line(buzz, point1).linear(buzz, point1);
    }

    public Path path1_2() {
        return Paths.curve(path1Start, path1Control1, path1).linear(path1Start, path1);
    }

    public Path path3() {
        return Paths.line(path1, point3).tangent();
    }

    public Path path4() {
        return Paths.line(point4Start, point4).linear(point4Start, point4);
    }

    public Path path5() {
        return Paths.line(point5Start, point5).linear(point5Start, point5);
    }

    public Path path6() {
        return Paths.line(point6Start, point6).linear(point6Start, point6);
    }

    public Path path7() {
        return Paths.line(point7Start, point7).linear(point7Start, point7);
    }

    public Path path8() {
        return Paths.curve(point8Start, point8Control1, point8).linear(point8Start, point8);
    }

    public Path path9() {
        return Paths.line(point9Start, point9).linear(point9Start, point9);
    }

    public Path path10() {
        return Paths.line(point10Start, point10).linear(point10Start, point10);
    }

    public Path path11() {
        return Paths.curve(point11Start, point11Control1, point11).linear(point11Start, point11);
    }
}

