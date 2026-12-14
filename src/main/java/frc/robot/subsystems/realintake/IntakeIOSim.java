package frc.robot.subsystems.realintake;

import static edu.wpi.first.units.Units.RPM;
import static edu.wpi.first.units.Units.Rotations;

import org.littletonrobotics.junction.mechanism.LoggedMechanism2d;
import org.littletonrobotics.junction.mechanism.LoggedMechanismObject2d;
import org.littletonrobotics.junction.mechanism.LoggedMechanismRoot2d;

import frc.robot.Constants.IntakeConstants;

import com.revrobotics.sim.SparkFlexSim;
import com.revrobotics.spark.SparkBase.ControlType;
import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.SparkBase.ResetMode;
import com.revrobotics.spark.SparkFlex;
import com.revrobotics.spark.config.ClosedLoopConfig;
import com.revrobotics.spark.config.EncoderConfig;
import com.revrobotics.spark.config.FeedForwardConfig;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.spark.config.SparkFlexConfig;

import edu.wpi.first.math.system.plant.DCMotor;
import edu.wpi.first.units.measure.Angle;
import edu.wpi.first.wpilibj.simulation.FlywheelSim;
import edu.wpi.first.wpilibj.simulation.SingleJointedArmSim;

public class IntakeIOSim {

    private DCMotor pivotDCMotor;
    private DCMotor intakeDCMotor;
    
    private SparkFlex pivotMotor;
    private SparkFlex intakeMotor;

    private SparkFlexSim pivotMotorSim;
    private SparkFlexSim intakeMotorSim;

    private SingleJointedArmSim armSim;
    private FlywheelSim spinSim;

    private final LoggedMechanism2d armMechanism = new LoggedMechanism2d(IntakeConstants.armMechanismWidth, IntakeConstants.armMechanismHeight);
    private final LoggedMechanismRoot2d armMechanismRoot = armMechanism.getRoot("intakeArm", 1.5, 1.5);;


    @SuppressWarnings("removal")
    public IntakeIOSim(){

        pivotDCMotor = DCMotor.getNeoVortex(1);
        intakeDCMotor = DCMotor.getNeoVortex(1);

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

        pivotMotorSim = new SparkFlexSim(pivotMotor, pivotDCMotor);
        intakeMotorSim = new SparkFlexSim(intakeMotor, intakeDCMotor);

        armSim = new SingleJointedArmSim(intakeDCMotor, 0, 0, 0, 0, 0, false, 0, null)
        spinSim = new new FlywheelSim(null, intakeDCMotor, null)
   
    }
    
   public void angleUp(Angle angle){
        pivotMotor.getClosedLoopController().setSetpoint(angle.in(Rotations), ControlType.kPosition);

    }

    public void angleDown(){

    }

    public void reverseIntake(){

    }

    public void stopIntake(){
        
    }
}
