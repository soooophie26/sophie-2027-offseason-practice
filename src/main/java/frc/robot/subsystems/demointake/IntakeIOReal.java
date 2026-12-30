package frc.robot.subsystems.demointake;

import static edu.wpi.first.units.Units.Amps;
import static edu.wpi.first.units.Units.RPM;
import static edu.wpi.first.units.Units.Rotations;

import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkBase.ControlType;
import com.revrobotics.spark.SparkFlex;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.ClosedLoopConfig;
import com.revrobotics.spark.config.EncoderConfig;
import com.revrobotics.spark.config.FeedForwardConfig;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.spark.config.SparkFlexConfig;
import edu.wpi.first.units.measure.Angle;
import edu.wpi.first.units.measure.AngularVelocity;
import frc.robot.Constants;
import frc.robot.Constants.IntakeConstants;

public class IntakeIOReal implements IntakeIO {

  // SparkFlex motors take the CAN ID and motor type
  // https://codedocs.revrobotics.com/java/com/revrobotics/spark/sparkflex
  private final SparkFlex pivotMotor =
      new SparkFlex(IntakeConstants.intakePivotMotor, MotorType.kBrushless);
  private final SparkFlex spinMotor =
      new SparkFlex(IntakeConstants.intakeSpinMotor, MotorType.kBrushless);

  public IntakeIOReal() {
    // Configure the motor using motor.configure
    // https://docs.revrobotics.com/revlib/spark/configuring-a-spark
    pivotMotor.configure(
        new SparkFlexConfig()
            .smartCurrentLimit(60)
            // pid
            // https://codedocs.revrobotics.com/java/com/revrobotics/spark/config/sparkbaseconfig#closedLoop
            .apply(
                new ClosedLoopConfig()
                    .pid(
                        Constants.IntakeConstants.pivotkP,
                        Constants.IntakeConstants.pivotkI,
                        Constants.IntakeConstants.pivotkD)
                    // https://codedocs.revrobotics.com/java/com/revrobotics/spark/config/feedforwardconfig
                    .apply(
                        new FeedForwardConfig()
                            .kV(Constants.IntakeConstants.pivotkV)
                            .kCos(Constants.IntakeConstants.pivotkCos)))
            // https://codedocs.revrobotics.com/java/com/revrobotics/spark/config/encoderconfig
            .apply(
                new EncoderConfig()
                    .positionConversionFactor(
                        Constants.IntakeConstants.intakePivotConversionFactor))
            .idleMode(IdleMode.kBrake),
        ResetMode.kResetSafeParameters,
        PersistMode.kNoPersistParameters);

    spinMotor.configure(
        new SparkFlexConfig()
            .inverted(true) // because it's mounted backwards
            .smartCurrentLimit(60)
            // pid
            // https://codedocs.revrobotics.com/java/com/revrobotics/spark/config/sparkbaseconfig#closedLoop
            .apply(
                new ClosedLoopConfig()
                    .pid(
                        Constants.IntakeConstants.spinkP,
                        Constants.IntakeConstants.spinkI,
                        Constants.IntakeConstants.spinkD)
                    // https://codedocs.revrobotics.com/java/com/revrobotics/spark/config/feedforwardconfig
                    .apply(new FeedForwardConfig().kV(Constants.IntakeConstants.spinkV)))
            .apply(
                new EncoderConfig()
                    .velocityConversionFactor(
                        Constants.IntakeConstants.intakeSpinConversionFactor)),
        ResetMode.kResetSafeParameters,
        PersistMode.kNoPersistParameters);

    // figure this out later
    pivotMotor.getEncoder().setPosition(Constants.IntakeConstants.startAngle.in(Rotations));
  }

  public void updateInputs(
      IntakeIOInputs
          inputs) { // updateInputs takes the IntakeIOInputs from the IntakeIO file and updates them
    // with the values from IntakeIOReal
    inputs.intakePivotAngle = Rotations.of(pivotMotor.getEncoder().getPosition());
    inputs.intakePivotCurrent = Amps.of(pivotMotor.getOutputCurrent());
    inputs.intakePivotAngularVelocity = RPM.of(pivotMotor.getEncoder().getVelocity());

    inputs.intakeSpinnerAngularVelocity = RPM.of(spinMotor.getEncoder().getVelocity());
    inputs.intakeSpinnerCurrent = Amps.of(spinMotor.getOutputCurrent());
  }

  public void runIntake(AngularVelocity rotations) {
    // DriverStation.reportError("Disabled Intake Motor because the belt snapped", true);
    // https://codedocs.revrobotics.com/java/com/revrobotics/spark/sparkbase#getClosedLoopController()
    spinMotor.getClosedLoopController().setSetpoint(rotations.in(RPM), ControlType.kVelocity);
  }

  public void pivotIntake(
      Angle rotation) { // how you're going to do it, this is where it actually runs
    // https://codedocs.revrobotics.com/java/com/revrobotics/spark/sparkbase#getClosedLoopController()
    pivotMotor.getClosedLoopController().setSetpoint(rotation.in(Rotations), ControlType.kPosition);
  }

  public void setIntakePosition(Angle position) {
    pivotMotor.getEncoder().setPosition(position.in(Rotations));
  }
}
