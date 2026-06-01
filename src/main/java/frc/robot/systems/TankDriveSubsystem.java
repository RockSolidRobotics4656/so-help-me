package frc.robot.systems;

import frc.robot.Constants.*;
import edu.wpi.first.wpilibj.drive.DifferentialDrive;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
// import edu.wpi.first.wpilibj2.command.Command;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.SparkLowLevel.MotorType;
 
public class TankDriveSubsystem extends SubsystemBase {
    // private final SparkMax m_leftLeadSparkMax;
    // private final SparkMax m_rightLeadSparkMax;
    public class TankDriveSubsystems {
        public static final SparkMax m_rightLeadSparkMax = 
            new SparkMax(Drivetrain.kDriveRightLeadCANID, MotorType.kBrushless);
        public static final SparkMax m_leftLeadSparkMax = 
            new SparkMax(Drivetrain.kDriveLeftLeadCANID, MotorType.kBrushless);
        public static final SparkMax m_rightFollowSparkMax = 
            new SparkMax(Drivetrain.kDriveRightFollowCANID, MotorType.kBrushless);
        public static final SparkMax m_leftFollowSparkMax = 
            new SparkMax(Drivetrain.kDriveLeftFollowCANID, MotorType.kBrushless);

        public static final DifferentialDrive m_robotDrive = 
            new DifferentialDrive(m_rightLeadSparkMax::set, 
                m_leftLeadSparkMax::set);
        public static final DifferentialDrive m_robotDrive2 = 
            new DifferentialDrive(m_rightFollowSparkMax::set, 
                m_leftFollowSparkMax::set);
                
        public static final SparkMaxConfig rightConfig = 
            new SparkMaxConfig();

        // m_rightLeadSparkMax.setCANTimeout(250);
        // m_leftLeadSparkMax.setCANTimeout(250);
    }

    //public class Drive {
    // public static final SparkMaxConfig rightConfig = 
    //   new SparkMaxConfig(); 

    // rightConfig.inverted(true);

    // m_leftFollowSparkMax.configure(Drive.rightConfig, 
    //   ResetMode.kResetSafeParameters, PersistMode.kNoPersistParameters);
    
    // m_leftLeadSparkMax.configure(Drive.rightConfig, 
    //   ResetMode.kResetSafeParameters, PersistMode.kNoPersistParameters);
    //   }

}