package frc.robot.configs;

import com.revrobotics.spark.config.FeedForwardConfig;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import frc.robot.Constants;

public final class ShooterConfig {
    public static final SparkMaxConfig launcherConfig = new SparkMaxConfig();
    public static final SparkMaxConfig FeedForwardConfig = new SparkMaxConfig();

    static {
        //set current limits for flywheels
        launcherConfig
        .idleMode(IdleMode.kBrake)
        .smartCurrentLimit(20);
        FeedForwardConfig
        .idleMode(IdleMode.kBrake)
        .smartCurrentLimit(20);

    }
}