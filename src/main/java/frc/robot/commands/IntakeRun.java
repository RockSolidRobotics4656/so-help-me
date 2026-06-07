package frc.robot.commands;

import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.Constants.General;
import frc.robot.Constants.Intake;
import frc.robot.systems.IntakeSubsystem;

public class IntakeRun extends Command {
    public final IntakeSubsystem m_subsystem;

    public IntakeRun(IntakeSubsystem subsystem) {
        m_subsystem = subsystem;
    }

    @Override
    public void initialize() {
        System.out.println("intake configured fully");
        IntakeSubsystem.runIntakeInConfig.inverted(true);
        IntakeSubsystem.runIntakeOutConfig.inverted(false);
    }

    @Override
    public void execute() {
        System.out.println("we have intake run");
        if (General.m_controller.getRightBumperButton()) {
            // run inward
            IntakeSubsystem.m_runIntakeMotor.configure(IntakeSubsystem.runIntakeInConfig, 
                ResetMode.kResetSafeParameters, PersistMode.kNoPersistParameters);
            IntakeSubsystem.m_runIntakeMotor.set(Intake.kRunMotorSpeed);
        } else if (General.m_controller.getLeftBumperButton()) {
            // run outward
            IntakeSubsystem.m_runIntakeMotor.configure(IntakeSubsystem.runIntakeOutConfig, 
                ResetMode.kResetSafeParameters, PersistMode.kNoPersistParameters);
            IntakeSubsystem.m_runIntakeMotor.set(Intake.kRunMotorSpeed);
        } else {
            // stop for both
            IntakeSubsystem.m_runIntakeMotor.set(0);
        }
        
    }

    @Override
    public void end(boolean interrupted) {
        IntakeSubsystem.m_runIntakeMotor.set(0);
    }

    @Override 
    public boolean isFinished() {
        return false;
    }

}
