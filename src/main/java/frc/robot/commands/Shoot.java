package frc.robot.commands;

import edu.wpi.first.wpilibj.Timer;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.systems.ShootSubsystem;
import frc.robot.Constants.General;
import frc.robot.Constants.Shooter;

public class Shoot extends Command {
  @SuppressWarnings("unused")
  private final ShootSubsystem m_shootSubsystem;

    public Shoot(ShootSubsystem subsystem) {
        // Use addRequirements() here to declare subsystem dependencies.
        m_shootSubsystem = subsystem;
        // addRequirements(Robot.m_shootSubsystem);
    }

    // Called when the command is initially scheduled.
    @Override
    public void initialize() {
      if (General.m_controller.getXButtonPressed() & !ShootSubsystem.shootIsMoving) {
        // spin up time for shooter
        System.out.println("Shoot init");
        ShootSubsystem.shootIsMoving = true;
        ShootSubsystem.shootStartTime = Timer.getTimestamp();
        ShootSubsystem.m_shootMotor.set(Shooter.kRunMotorSpeed);
      }

    }

    // Called every time the scheduler runs while the command is scheduled.
    @Override
    public void execute() {
      if (General.m_controller.getXButton() & 
        (Timer.getTimestamp() -ShootSubsystem.shootStartTime) > (Shooter.kKickDelay - 0.1) &
        (Timer.getTimestamp() -ShootSubsystem.shootStartTime) < Shooter.kKickDelay) {
          ShootSubsystem.m_backKickMotor.set(0);
          ShootSubsystem.m_frontKickMotor.set(0);
      }

      if (General.m_controller.getXButton() & 
        (Timer.getTimestamp() -ShootSubsystem.shootStartTime) > Shooter.kKickDelay) {
          System.out.println("start kick");
          ShootSubsystem.m_shootMotor.set(Shooter.kRunMotorSpeed);
          ShootSubsystem.m_backKickMotor.set(Shooter.kKickMotorSpeed);
          ShootSubsystem.m_frontKickMotor.set(Shooter.kFrontKickMotorSpeed);
      }

      if (General.m_controller.getXButtonReleased() & ShootSubsystem.shootIsMoving) {
          System.out.println("Shoot Stopper");
          ShootSubsystem.m_shootMotor.set(Shooter.kStoppedMotor);
          ShootSubsystem.m_backKickMotor.set(Shooter.kStoppedMotor);
          ShootSubsystem.m_frontKickMotor.set(Shooter.kStoppedMotor);
          ShootSubsystem.shootIsMoving = false;
      }
      
    }

    // Called once the command ends or is interrupted.
    @Override
    public void end(boolean interrupted) {
    }

    // Returns true when the command should end.
    @Override
    public boolean isFinished() {
        return false;
    }

}
