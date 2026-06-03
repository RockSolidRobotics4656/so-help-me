package frc.robot.systems;

import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.SparkMax;

import edu.wpi.first.wpilibj.DigitalInput;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.Climb;
// import frc.robot.Constants.Intake;

public class ClimbSubsystem extends SubsystemBase {
    public static final SparkMaxConfig climbUp  = new SparkMaxConfig();
    public static final SparkMaxConfig climbDown  = new SparkMaxConfig();

    public static final SparkMax m_climbTop = 
        new SparkMax(Climb.kTopMotorCANID, MotorType.kBrushless);
    public static final SparkMax m_climbBottom = 
        new SparkMax(Climb.kBottomMotorCANID, MotorType.kBrushless);
    
    public static final DigitalInput m_climbTopLimitSwitch = 
        new DigitalInput(Climb.kTopLimitSwitchDIOPort);
    public static final DigitalInput m_climbBottomLimitSwitch = 
        new DigitalInput(Climb.kBottomLimitSwitchDIOPort);


    public void ClimbSubsystems() {
            climbUp.inverted(false);
            climbDown.inverted(true);
    }

}
