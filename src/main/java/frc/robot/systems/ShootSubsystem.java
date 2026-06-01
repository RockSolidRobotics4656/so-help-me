package frc.robot.systems;

import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkMaxConfig;

import edu.wpi.first.wpilibj.Timer;
import frc.robot.Constants.Shooter;

public class ShootSubsystem {
    // motors
    public static final SparkMax m_shootMotor = new SparkMax
      (Shooter.kRunMotorCANID, MotorType.kBrushless);
    public static final SparkMax m_backKickMotor = new SparkMax
      (Shooter.kBackKickMotorCANID, MotorType.kBrushed);
    public static final SparkMax m_frontKickMotor = new SparkMax(Shooter.kFrontKickCANID, MotorType.kBrushless);

    // variable
    public static Boolean shootIsMoving = false;
    public static Double shootStartTime = 0.0;
    
    //timer
    final Timer m_timeSave = new Timer();

    //config
    public static final SparkMaxConfig frontKickConfig = 
      new SparkMaxConfig();

}
