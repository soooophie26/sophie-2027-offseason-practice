package frc.robot.subsystems.realintake;

import static edu.wpi.first.units.Units.Degrees;

import edu.wpi.first.units.measure.Angle;
import edu.wpi.first.units.measure.AngularVelocity;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Intake extends SubsystemBase {

  // change angle
  // turn on intake
  // turn off intake
  // run intake the other way

  private final IntakeIO io;
  public Angle intakeAngle;
  public double intakeSpeed;

  public Intake(IntakeIO io) {
    this.io = io;
  }

  public void changeAngle(Angle angle) {
    // Angle currentAngle = motor.getDegrees()
    io.changeAngle(/*currentAngle + */ angle); // get currentangle + angle
  }

  public void angleUp() {
    this.changeAngle(Degrees.of(30));
  }

  public void angleDown() {
    io.changeAngle(Degrees.of(30));
  }

  public void runIntake(AngularVelocity intakeSpeed) {
    io.runIntake(intakeSpeed);
  }

  public void periodic() {}
}
