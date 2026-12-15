package org.firstinspires.ftc.teamcode.abstractions;

import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;

public class OpModeStorage {
    private Follower follower;
    public static Pose autonomousEndPose = new Pose(0, 0, 0);
    public OpModeStorage(Follower follower) {
        this.follower = follower;
    }
    public void sendPose(){
        autonomousEndPose = follower.pose();
    }

}