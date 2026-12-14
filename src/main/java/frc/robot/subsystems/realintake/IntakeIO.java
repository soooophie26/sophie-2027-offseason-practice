package frc.robot.subsystems.realintake;

import static edu.wpi.first.units.Units.Amps;
import static edu.wpi.first.units.Units.RPM;
import static edu.wpi.first.units.Units.Rotations;

import org.littletonrobotics.junction.AutoLog;

import edu.wpi.first.units.measure.Angle;
import edu.wpi.first.units.measure.AngularVelocity;
import edu.wpi.first.units.measure.Current;

public interface IntakeIO {
    @AutoLog
    public static class IntakeIOInputs {
        public AngularVelocity intakeVelocity =  RPM.of(0);
        public AngularVelocity intakeVelocitySetpoint =  RPM.of(0);
        public Current intakeCurrent = Amps.of(0);

        public AngularVelocity pivotAngularVelocity = RPM.of(0);
        public Angle pivotAngleSetpoint = Rotations.of(0);
        public Current pivotCurrent = Amps.of(0);
        public Angle pivotAngle = Rotations.of(0); 
    }

    public default void changeAngle(Angle angle){}

    public default void runIntake(double intakeSpeed){}
}