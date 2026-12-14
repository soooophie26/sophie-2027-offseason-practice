package frc.robot.subsystems.realintake;

import com.revrobotics.spark.SparkFlex;

import static edu.wpi.first.units.Units.Amps;
import static edu.wpi.first.units.Units.RPM;
import static edu.wpi.first.units.Units.Rotations;

import com.revrobotics.spark.SparkBase.ControlType;
import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.SparkBase.ResetMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.spark.config.ClosedLoopConfig;
import com.revrobotics.spark.config.EncoderConfig;
import com.revrobotics.spark.config.FeedForwardConfig;
import com.revrobotics.spark.config.SparkFlexConfig;

import edu.wpi.first.units.measure.Angle;
import edu.wpi.first.units.measure.AngularVelocity;
import edu.wpi.first.units.measure.Current;
import frc.robot.Constants;
import frc.robot.Constants.IntakeConstants;
import frc.robot.subsystems.realintake.IntakeIO.IntakeIOInputs;

public class IntakeIOReal {

    //check constants for these
    private SparkFlex pivotMotor = new SparkFlex(Constants.IntakeConstants.intakePivotMotor, MotorType.kBrushless);
    private SparkFlex intakeMotor = new SparkFlex(Constants.IntakeConstants.intakeSpinMotor, MotorType.kBrushless);

    @SuppressWarnings("removal") //not sure what's up with this
    public IntakeIOReal(){
        SparkFlexConfig pivotConfig = new SparkFlexConfig();
        pivotConfig
            .smartCurrentLimit(60)
            .idleMode(IdleMode.kBrake)
            .apply(
                new ClosedLoopConfig()
                    .pid(
                        IntakeConstants.pivotkP, 
                        IntakeConstants.pivotkI, 
                        IntakeConstants.pivotkD)
                    .apply(
                        new FeedForwardConfig().kV(IntakeConstants.pivotkV).kCos(IntakeConstants.pivotkCos)
                    )    
            )
            .apply(
                new EncoderConfig().positionConversionFactor(IntakeConstants.intakePivotConversionFactor)
            ); 

        pivotMotor.configure(pivotConfig, ResetMode.kResetSafeParameters, PersistMode.kNoPersistParameters);

        SparkFlexConfig intakeConfig = new SparkFlexConfig();
        intakeConfig
            .inverted(true)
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
        intakeMotor.configure(intakeConfig, ResetMode.kResetSafeParameters, PersistMode.kNoPersistParameters);


    }

    public void updateInputs(IntakeIOInputs inputs){
        inputs.intakeVelocity =  RPM.of(intakeMotor.getEncoder().getVelocity());
        inputs.intakeVelocitySetpoint =  RPM.of(0);
        inputs.intakeVelocitySetpoint =  RPM.of(0);
        inputs.intakeCurrent = Amps.of(0);

        inputs.pivotAngularVelocity = RPM.of(0);
        inputs.pivotAngleSetpoint = Rotations.of(0);
        inputs.pivotCurrent = Amps.of(0);
        inputs.pivotAngle = Rotations.of(0); 
    }
    public void changeAngle(Angle angle){
        pivotMotor.getClosedLoopController().setSetpoint(angle.in(Rotations), ControlType.kVelocity);
    }

    public void runIntake(double intakeSpeed){ //I know this isn't right
        intakeMotor.getClosedLoopController().setSetpoint(intakeSpeed, ControlType.kVelocity);
    }
}
