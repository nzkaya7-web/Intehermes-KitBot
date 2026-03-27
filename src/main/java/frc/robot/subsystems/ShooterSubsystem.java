// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.ShooterConstants;

public class ShooterSubsystem extends SubsystemBase {

  private final SparkMax m_shooterMotor = new SparkMax(ShooterConstants.kShooterMotorPort, MotorType.kBrushless);
  private boolean m_running = false;

  /** B tuşuna basıldığında çalışır/durur (toggle) */
  public void toggle() {
    m_running = !m_running;
    m_shooterMotor.set(m_running ? ShooterConstants.kShooterSpeed : 0);
  }

  @Override
  public void periodic() {}
}
