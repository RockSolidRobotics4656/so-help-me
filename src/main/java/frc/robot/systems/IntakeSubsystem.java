package frc.robot.systems;

import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkMaxConfig;

import edu.wpi.first.wpilibj.DigitalInput;
import frc.robot.Constants.Intake;

public class IntakeSubsystem {
    // deploy intake
        public static final SparkMax m_deployIntakeMotor = 
            new SparkMax(Intake.kDeployMotorCANID, MotorType.kBrushed);

        public static final DigitalInput m_intakeUpLimitSwitch = 
            new DigitalInput(Intake.kUpLimitSwitchDIOPort);
        public static final DigitalInput m_intakeDownLimitSwitch = 
            new DigitalInput(Intake.kDownLimitSwitchDIOPort);

        public static Boolean m_intakeIsMoving = false;
        public static double deployIntakeTime = 0.0;
    
        public static SparkMaxConfig upIntakeConfig = 
            new SparkMaxConfig();
        public static SparkMaxConfig downIntakeConfig = 
            new SparkMaxConfig();

    // run intake configs
        public static final SparkMax m_runIntakeMotor = 
            new SparkMax(Intake.kRunMotorCANID, MotorType.kBrushed);

        public static SparkMaxConfig runIntakeInConfig = 
            new SparkMaxConfig();
        public static SparkMaxConfig runIntakeOutConfig = 
            new SparkMaxConfig();  
}
