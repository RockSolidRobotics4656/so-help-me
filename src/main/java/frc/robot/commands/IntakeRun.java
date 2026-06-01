package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.Constants.General;
import frc.robot.Constants.Intake;
import frc.robot.systems.IntakeSubsystem;

public class IntakeRun extends Command {
    @Override
    public void initialize() {
        System.out.println("intake configured fully");
    }

    @Override
    public void execute() {
        System.out.println("we have f###### intake run");
        if (General.m_controller.getRightBumperButton()) {
            IntakeSubsystem.m_runIntakeMotor.set(Intake.kRunMotorSpeed);
        } else if (General.m_controller.getLeftTriggerAxis() > .5 & 
            General.m_controller.getRightBumperButton()) {
                IntakeSubsystem.m_runIntakeMotor.set(Intake.kRunMotorSpeed);
        } else {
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
