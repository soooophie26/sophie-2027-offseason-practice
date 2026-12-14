package frc.robot.subsystems.drive;

import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.SparkBase.ResetMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.ClosedLoopConfig;
import com.revrobotics.spark.config.EncoderConfig;
import com.revrobotics.spark.config.FeedForwardConfig;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.spark.config.SparkMaxConfig;

import edu.wpi.first.math.kinematics.DifferentialDriveWheelSpeeds;
import edu.wpi.first.wpilibj.drive.DifferentialDrive;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;
import frc.robot.Constants.IntakeConstants;

public class DriveSubsystem extends SubsystemBase {

    private final SparkMax leftLeadMotor;
    private final SparkMax leftFollowMotor;
    private final SparkMax rightLeadMotor;
    private final SparkMax rightFollowMotor;

    private final DifferentialDrive drive;

    public DriveSubsystem(){
        leftLeadMotor = new SparkMax(Constants.DriveConstants.leftLeadMotor, MotorType.kBrushed);
        leftFollowMotor = new SparkMax(Constants.DriveConstants.leftFollowMotor, MotorType.kBrushed);
        rightLeadMotor = new SparkMax(Constants.DriveConstants.rightLeadMotor, MotorType.kBrushed);
        rightFollowMotor = new SparkMax(Constants.DriveConstants.rightFollowMotor, MotorType.kBrushed);

        drive = new DifferentialDrive(leftLeadMotor::set, rightLeadMotor::set);

        SparkMaxConfig leftLeadConfig = new SparkMaxConfig();
        leftLeadConfig.inverted(true)
            .smartCurrentLimit(60)
            .idleMode(IdleMode.kBrake)
            .apply(
                new ClosedLoopConfig()
                    .pid(
                        IntakeConstants.spinkP, 
                        IntakeConstants.spinkI, 
                        IntakeConstants.spinkD)
                    .apply(
                        new FeedForwardConfig().kV(IntakeConstants.spinkV)
                    )    
            )
            .apply(
                new EncoderConfig().positionConversionFactor(IntakeConstants.intakeSpinConversionFactor)
            );
        leftLeadMotor.configure(leftLeadConfig, ResetMode.kResetSafeParameters, PersistMode.kNoPersistParameters);
        leftFollowMotor.configure(new SparkMaxConfig().follow(leftLeadMotor), ResetMode.kResetSafeParameters, PersistMode.kNoPersistParameters);
        SparkMaxConfig rightLeadConfig = new SparkMaxConfig();
        rightLeadConfig.inverted(true)
            .smartCurrentLimit(60)
            .idleMode(IdleMode.kBrake)
            .apply(
                new ClosedLoopConfig()
                    .pid(
                        IntakeConstants.spinkP, 
                        IntakeConstants.spinkI, 
                        IntakeConstants.spinkD)
                    .apply(
                        new FeedForwardConfig().kV(IntakeConstants.spinkV)
                    )    
            )
            .apply(
                new EncoderConfig().positionConversionFactor(IntakeConstants.intakeSpinConversionFactor)
            );
        rightFollowMotor.configure(new SparkMaxConfig().follow(rightLeadMotor), ResetMode.kResetSafeParameters, PersistMode.kNoPersistParameters);
    }


    public void arcadeDrive(double fwd, double rot) {
    drive.arcadeDrive(fwd, rot);
    }

    public void runLeftMotor(double speed){
        leftLeadMotor.set(speed);
    }

    public void runRightMotor(double speed){
        rightLeadMotor.set(speed);
    }

    public void tankDriveVolts(double leftVolts, double rightVolts) {
        leftLeadMotor.setVoltage(leftVolts);
        rightLeadMotor.setVoltage(rightVolts);
        drive.feed();
    }

    //https://docs.wpilib.org/en/stable/docs/software/pathplanning/trajectory-tutorial/creating-drive-subsystem.html
    public void periodic(){

    }
}
