package frc.robot.commands;

import frc.robot.Constants.General;
import frc.robot.Constants.Intake;
// import frc.robot.Constants.*;
import frc.robot.systems.IntakeSubsystem;
import edu.wpi.first.wpilibj.Timer;
// import frc.robot.systems.TankDriveSubsystem;
// import frc.robot.systems.TankDriveSubsystem.TankDriveSubsystems;
// import edu.wpi.first.wpilibj2.command.Command;
// import java.util.function.DoubleSupplier;
// import com.revrobotics.PersistMode;
// import com.revrobotics.ResetMode;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Subsystem;

public class IntakeDeploy extends Command {
    private final IntakeSubsystem m_deploySubsystem;
    private double m_isUp = 0.0;

    public IntakeDeploy(IntakeSubsystem subsystem) {
        m_deploySubsystem = subsystem;
        addRequirements(!IntakeSubsystem.m_intakeUpLimitSwitch.get() ? (Subsystem) m_deploySubsystem : null);
    }

    @Override
    public void initialize() {
        System.out.println("intake configured fully");
    }

    @Override
    public void execute() {
        System.out.println("we have f###### intake deploy");
        if (!IntakeSubsystem.m_intakeDownLimitSwitch.get() & General.m_controller.getBButton()) {
            IntakeSubsystem.m_deployIntakeMotor.set(Intake.kDeployMotorDownSpeed);
        } else if (!IntakeSubsystem.m_intakeUpLimitSwitch.get() & 
            !General.m_controller.getBButton() & (Timer.getMatchTime() - m_isUp) > .2) {
                IntakeSubsystem.m_deployIntakeMotor.set(Intake.kDeployMotorUpSpeed);
                // m_isUp = Timer.getMatchTime();
        } else if (IntakeSubsystem.m_intakeUpLimitSwitch.get()) {
            m_isUp = Timer.getMatchTime();
        }
        else {
            IntakeSubsystem.m_deployIntakeMotor.set(0);
        }

    }

    @Override
    public void end(boolean interrupted) {
        IntakeSubsystem.m_deployIntakeMotor.set(0);
    }

    @Override 
    public boolean isFinished() {
        return false;
    }
    // public void 
}
