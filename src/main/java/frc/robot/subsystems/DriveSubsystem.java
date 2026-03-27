// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.SparkBase.ResetMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkMaxConfig;
import edu.wpi.first.wpilibj.drive.DifferentialDrive;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.DriveConstants;

public class DriveSubsystem extends SubsystemBase {

  // SparkMax motor kontrolcüleri (kBrushed = CIM gibi fırçalı motor, kBrushless = NEO için değiştir)
  private final SparkMax m_leftMotor = new SparkMax(DriveConstants.kLeftMotorPort, MotorType.kBrushless);
  private final SparkMax m_rightMotor = new SparkMax(DriveConstants.kRightMotorPort, MotorType.kBrushless);

  private final DifferentialDrive m_drive = new DifferentialDrive(m_leftMotor::set, m_rightMotor::set);

  public DriveSubsystem() {
    // Sağ motor ters çevrildi (tank drive'da zıt yöne bakar)
    SparkMaxConfig rightConfig = new SparkMaxConfig();
    rightConfig.inverted(true);
    m_rightMotor.configure(rightConfig, ResetMode.kNoResetSafeParameters, PersistMode.kNoPersistParameters);
  }

  /**
   * Tank drive sürüşü - sol ve sağ çubuk değerleri ile
   * @param leftSpeed Sol taraf hızı (-1.0 ile 1.0 arası)
   * @param rightSpeed Sağ taraf hızı (-1.0 ile 1.0 arası)
   */
  public void tankDrive(double leftSpeed, double rightSpeed) {
    m_drive.tankDrive(leftSpeed, rightSpeed);
  }

  @Override
  public void periodic() {}
}
