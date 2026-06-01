package frc.robot.commands;

import frc.robot.Constants.*;
import frc.robot.systems.TankDriveSubsystem;
import frc.robot.systems.TankDriveSubsystem.TankDriveSubsystems;
import edu.wpi.first.wpilibj2.command.Command;
import java.util.function.DoubleSupplier;
import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;

public class Drive extends Command {
    // @SuppressWarnings("unused")
    public final TankDriveSubsystem m_subsystem;

    public Drive(TankDriveSubsystem subsystem) {
        m_subsystem = subsystem;
        addRequirements(subsystem);
    }
    
    @Override
    public void initialize() {
        System.out.println("drive configured fully");
        TankDriveSubsystems.rightConfig.inverted(true);

        TankDriveSubsystems.m_leftFollowSparkMax.configure(TankDriveSubsystems.rightConfig, 
            ResetMode.kResetSafeParameters, PersistMode.kNoPersistParameters);
    
        TankDriveSubsystems.m_leftLeadSparkMax.configure(TankDriveSubsystems.rightConfig, 
            ResetMode.kResetSafeParameters, PersistMode.kNoPersistParameters);
    }

    @Override
    public void execute() {
        System.out.println("we have drive");
        TankDriveSubsystems.m_robotDrive.arcadeDrive(General.m_controller.getLeftY() * Drivetrain.kSpeedFactor, -General.m_controller.getLeftX() * Drivetrain.kTurnFactor);
        TankDriveSubsystems.m_robotDrive2.arcadeDrive(General.m_controller.getLeftY() * Drivetrain.kSpeedFactor, -General.m_controller.getLeftX() * Drivetrain.kTurnFactor);
    }

    @Override
    public void end(boolean interupted) {}

    @Override
    public boolean isFinished() {
        System.out.println("It's done.");
        return false;
    }

    public Command driveArcade(DoubleSupplier xSpeed, DoubleSupplier zRotation) {
        return m_subsystem.run(() -> TankDriveSubsystems.m_robotDrive.arcadeDrive
            (xSpeed.getAsDouble(), zRotation.getAsDouble()));

    }

}