package frc.robot;

import frc.robot.Constants.General;
import frc.robot.systems.ShootSubsystem;
import frc.robot.systems.TankDriveSubsystem;
import frc.robot.systems.TankDriveSubsystem.TankDriveSubsystems;
import frc.robot.systems.ClimbSubsystem;
import frc.robot.systems.IntakeSubsystem;
import frc.robot.commands.ClimbDown;
import frc.robot.commands.ClimbUp;
import frc.robot.commands.Drive;
import frc.robot.commands.IntakeDeploy;
import frc.robot.commands.IntakeRun;
import frc.robot.commands.Shoot;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.CommandScheduler;
import edu.wpi.first.wpilibj.TimedRobot;
// import edu.wpi.first.wpilibj.Timer;
import edu.wpi.first.cameraserver.CameraServer;
import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;

/* ----------------------------------------------------------------- */
public class Robot extends TimedRobot {
  // definitions and objects. see config for ids

  // create a TankDriveSubsystem instance and wire the Drive command to it
  private final TankDriveSubsystem m_tankDrive = new TankDriveSubsystem();
  private final IntakeSubsystem m_intakeGeneral = new IntakeSubsystem();
  private final ClimbSubsystem m_climbGeneral = new ClimbSubsystem();
  public final static ShootSubsystem m_shootSubsystem = new ShootSubsystem();

  // general objects (not specific to a subsystem)
  private Command m_driveCommand = new Drive(m_tankDrive);;
  private Command m_intakeDeployCommand = new IntakeDeploy(m_intakeGeneral);
  private Command m_intakeRunCommand = new IntakeRun(m_intakeGeneral);
  private Command m_ClimbUpCommand = new ClimbUp(m_climbGeneral);
  private Command m_ClimbDownCommand = new ClimbDown(m_climbGeneral);
  private Command m_shootCommand = new Shoot(m_shootSubsystem);

  // cam stuff
   Thread m_visionThread; 
  
  // command scheduler
  CommandScheduler m_commandScheduler = CommandScheduler.getInstance();
    // CommandXboxController commandController = new CommandXboxController(1); // Creates a CommandXboxController on port 1.    Trigger x = commandController.x();
    // Trigger y = commandController.y();
    // Trigger b = commandController.b();

/* Called once at the beginning of the robot program. */
  
  public Robot() {
    new TankDriveSubsystem();
    new IntakeSubsystem();
    new ShootSubsystem();
    new ClimbSubsystem();

    // shoot config
    ShootSubsystem.m_frontKickMotor.configure(ShootSubsystem.frontKickConfig, 
      ResetMode.kResetSafeParameters, PersistMode.kNoPersistParameters);

    //intake config
    IntakeSubsystem.downIntakeConfig.inverted(false);
    IntakeSubsystem.upIntakeConfig.inverted(true);
    IntakeSubsystem.runIntakeInConfig.inverted(false);
    IntakeSubsystem.runIntakeOutConfig.inverted(true);

    // camera config if camera
    CameraServer.startAutomaticCapture();
  }

  @Override
  public void teleopInit() {
    // this runs once at the start of teleop
    IntakeSubsystem.m_deployIntakeMotor.set(0);
    ShootSubsystem.m_backKickMotor.set(0);
    IntakeSubsystem.m_runIntakeMotor.set(0);
    ShootSubsystem.m_shootMotor.set(0);
    TankDriveSubsystems.m_robotDrive.arcadeDrive(0, 0);
    TankDriveSubsystems.m_robotDrive2.arcadeDrive(0, 0);
    System.out.println("Teleop ready...");
  }

  /* ---------------------------------------------- */
  @Override
  public void teleopPeriodic() {
    // drive
      if (m_driveCommand != null) {
        CommandScheduler.getInstance().schedule(m_driveCommand);
        CommandScheduler.getInstance().run();
      }

    // intake
      if (!m_intakeDeployCommand.isScheduled() & !IntakeSubsystem.m_intakeUpLimitSwitch.get() & 
        !General.m_controller.getBButton()) {
          // intake go up
          CommandScheduler.getInstance().schedule(m_intakeDeployCommand);
          CommandScheduler.getInstance().run();
      }

      if (!m_intakeDeployCommand.isScheduled() & !IntakeSubsystem.m_intakeDownLimitSwitch.get() & 
        General.m_controller.getBButton()) {
          // intake go down
          CommandScheduler.getInstance().schedule(m_intakeDeployCommand);
          CommandScheduler.getInstance().run();
      } else {
        CommandScheduler.getInstance().cancel(m_intakeDeployCommand);
      }

      if (General.m_controller.getRightBumperButton() | General.m_controller.getLeftBumperButton()) {
        // run the intake, or something
        CommandScheduler.getInstance().schedule(m_intakeRunCommand);
        CommandScheduler.getInstance().run();
      } else {
        CommandScheduler.getInstance().cancel(m_intakeRunCommand);
      }

    // climb
      if (!m_ClimbDownCommand.isScheduled() & !ClimbSubsystem.m_climbTopLimitSwitch.get() & 
        General.m_controller.getPOV() == 0) {
          CommandScheduler.getInstance().schedule(m_ClimbUpCommand);
          CommandScheduler.getInstance().run();
      } else if (!m_ClimbUpCommand.isScheduled() & !ClimbSubsystem.m_climbBottomLimitSwitch.get() & 
        General.m_controller.getPOV() == 180) {
          CommandScheduler.getInstance().schedule(m_ClimbDownCommand);
          CommandScheduler.getInstance().run();
      } else {
        ClimbSubsystem.m_climbTop.set(0);
        ClimbSubsystem.m_climbBottom.set(0);
      }

    // shoot
    if (General.m_controller.getXButton()) {
      System.out.println("shootin'");
      CommandScheduler.getInstance().schedule(m_shootCommand);
      CommandScheduler.getInstance().run();
    }

  }

}