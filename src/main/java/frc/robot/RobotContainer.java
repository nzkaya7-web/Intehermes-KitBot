// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.InstantCommand;
import edu.wpi.first.wpilibj2.command.RunCommand;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import frc.robot.Constants.OperatorConstants;
import frc.robot.subsystems.DriveSubsystem;
import frc.robot.subsystems.IntakeSubsystem;
import frc.robot.subsystems.ShooterSubsystem;

public class RobotContainer {

  private final DriveSubsystem m_driveSubsystem = new DriveSubsystem();
  private final ShooterSubsystem m_shooterSubsystem = new ShooterSubsystem();
  private final IntakeSubsystem m_intakeSubsystem = new IntakeSubsystem();

  private final CommandXboxController m_driverController =
      new CommandXboxController(OperatorConstants.kDriverControllerPort);

  public RobotContainer() {
    configureBindings();

    // Tank drive: sol çubuk sol tekerlek, sağ çubuk sağ tekerlek
    m_driveSubsystem.setDefaultCommand(
        new RunCommand(
            () -> m_driveSubsystem.tankDrive(
                -m_driverController.getLeftY(),
                -m_driverController.getRightY()),
            m_driveSubsystem));
  }

  private void configureBindings() {
    // B tuşu: Shooter aç/kapat (toggle)
    m_driverController.b().onTrue(new InstantCommand(m_shooterSubsystem::toggle, m_shooterSubsystem));

    // A tuşu: Intake aç/kapat (toggle)
    m_driverController.a().onTrue(new InstantCommand(m_intakeSubsystem::toggle, m_intakeSubsystem));
  }

  public Command getAutonomousCommand() {
    return null;
  }
}
