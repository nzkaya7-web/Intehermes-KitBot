// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

public final class Constants {

  public static class OperatorConstants {
    public static final int kDriverControllerPort = 0;
  }

  public static class DriveConstants {
    public static final int kLeftMotorPort = 28;  // Sol motor CAN ID
    public static final int kRightMotorPort = 27; // Sağ motor CAN ID
  }

  public static class ShooterConstants {
    public static final int kShooterMotorPort = 31; // Shooter motor CAN ID
    public static final double kShooterSpeed = 1.0;
  }

  public static class IntakeConstants {
    public static final int kIntakeMotorPort = 47; // Intake motor CAN ID
    public static final double kIntakeSpeed = 0.8;
  }
}
