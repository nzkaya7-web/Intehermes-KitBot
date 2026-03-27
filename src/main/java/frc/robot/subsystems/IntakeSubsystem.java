// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.IntakeConstants;

public class IntakeSubsystem extends SubsystemBase {

  private final SparkMax m_intakeMotor = new SparkMax(IntakeConstants.kIntakeMotorPort, MotorType.kBrushless);
  private boolean m_running = false;

  /** A tuşuna basıldığında çalışır/durur (toggle) */
  public void toggle() {
    m_running = !m_running;
    m_intakeMotor.set(m_running ? IntakeConstants.kIntakeSpeed : 0);
  }

  @Override
  public void periodic() {}
}
