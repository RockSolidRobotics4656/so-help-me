package frc.robot.commands;


import frc.robot.Constants.Climb;
import frc.robot.Constants.General;
import frc.robot.systems.ClimbSubsystem;
import edu.wpi.first.wpilibj2.command.Command;

import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;

public class ClimbUp extends Command {
    @SuppressWarnings("unused")
    private final ClimbSubsystem m_climbsubsystem;
    
    public ClimbUp(ClimbSubsystem climbsubsystem) {
            m_climbsubsystem = climbsubsystem;
            // addRequirements(!ClimbSubsystem.m_climbTopLimitSwitch.get() ? (Subsystem) m_climbsubsystem : null);
    }

    @Override
    public void initialize() {
        System.out.println("drive configured fully");
        ClimbSubsystem.m_climbTop.configure(ClimbSubsystem.climbUpConfig, 
            ResetMode.kResetSafeParameters, PersistMode.kNoPersistParameters);
        ClimbSubsystem.m_climbBottom.configure(ClimbSubsystem.climbDownConfig, 
            ResetMode.kResetSafeParameters, PersistMode.kNoPersistParameters);
    }

    @Override
    public void execute() {
        System.out.println("we have climb");
        if (/*General.m_controller.getLeftTriggerAxis() > .5 &*/ General.m_controller.getPOV() == 0 & !ClimbSubsystem.m_climbTopLimitSwitch.get()) {
        ClimbSubsystem.m_climbTop.set(General.m_controller.getRightY() * Climb.kClimbSpeed);
        ClimbSubsystem.m_climbBottom.set(General.m_controller.getRightY() * Climb.kClimbSpeed);
    } else { 
        ClimbSubsystem.m_climbTop.set(0);
        ClimbSubsystem.m_climbBottom.set(0);
    }

    }
    @Override
    public void end(boolean interupted) {
        ClimbSubsystem.m_climbTop.set(0);
        ClimbSubsystem.m_climbBottom.set(0);
    }

    @Override
    public boolean isFinished() {
        System.out.println("It's done.");
        return false;
    }

}
