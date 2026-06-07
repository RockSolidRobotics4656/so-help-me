package frc.robot.commands;

import frc.robot.Constants.General;
import frc.robot.Constants.Intake;
import frc.robot.systems.IntakeSubsystem;
import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import edu.wpi.first.wpilibj.Timer;
import edu.wpi.first.wpilibj2.command.Command;

public class IntakeDeploy extends Command {
    @SuppressWarnings("unused")
    private final IntakeSubsystem m_deploySubsystem;
    private double m_intakeIsUp = 0.0;

    public IntakeDeploy(IntakeSubsystem subsystem) {
        m_deploySubsystem = subsystem;
    }

    @Override
    public void initialize() {
        System.out.println("intake configured fully");
        IntakeSubsystem.downIntakeConfig.inverted(false);
        IntakeSubsystem.upIntakeConfig.inverted(true);
    }

    @Override
    public void execute() {
        System.out.println("we have intake deploy");
        if (!IntakeSubsystem.m_intakeDownLimitSwitch.get() & General.m_controller.getBButton()) {
            // intake goes down
            IntakeSubsystem.m_deployIntakeMotor.configure(IntakeSubsystem.downIntakeConfig,
                ResetMode.kNoResetSafeParameters, PersistMode.kNoPersistParameters);
            IntakeSubsystem.m_deployIntakeMotor.set(Intake.kDeployMotorDownSpeed);
        } else if (!IntakeSubsystem.m_intakeUpLimitSwitch.get() & 
            !General.m_controller.getBButton() & (Timer.getMatchTime() - m_intakeIsUp) > .2) {
                // auto-up
                IntakeSubsystem.m_deployIntakeMotor.configure(IntakeSubsystem.upIntakeConfig,
                    ResetMode.kNoResetSafeParameters, PersistMode.kNoPersistParameters);
                IntakeSubsystem.m_deployIntakeMotor.set(Intake.kDeployMotorUpSpeed);
        } else if (IntakeSubsystem.m_intakeUpLimitSwitch.get()) {
            // just for the auto-up
            m_intakeIsUp = Timer.getMatchTime();
        } else {
            // if y'all need this stopped
            IntakeSubsystem.m_deployIntakeMotor.set(0);
        }

    }

    @Override
    public void end(boolean interrupted) {
        IntakeSubsystem.m_deployIntakeMotor.set(0);
    }

    @Override 
    public boolean isFinished() {
        IntakeSubsystem.m_deployIntakeMotor.set(0);
        return false;
    }
    
}