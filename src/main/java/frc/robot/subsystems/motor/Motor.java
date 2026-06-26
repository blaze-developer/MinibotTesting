package frc.robot.subsystems.motor;

import edu.wpi.first.units.measure.Angle;
import edu.wpi.first.units.measure.AngularVelocity;
import edu.wpi.first.units.measure.Voltage;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import org.littletonrobotics.junction.Logger;

public class Motor extends SubsystemBase {
  private final MotorIO io;
  private final MotorInputsAutoLogged inputs = new MotorInputsAutoLogged();

  public Motor(MotorIO io) {
    this.io = io;
  }

  @Override
  public void periodic() {
    io.updateInputs(inputs);
    Logger.processInputs(getName(), inputs);
  }

  public Command velocity(AngularVelocity velocity) {
    return startEnd(() -> runVelocitySetpoint(velocity), io::stop);
  }

  public Command voltage(Voltage volts) {
    return runEnd(() -> io.runVoltage(volts), io::stop);
  }

  public Command position(Angle position) {
    return startEnd(() -> runPositionSetpoint(position), io::stop);
  }

  public Command fraction(double fract) {
    return runEnd(() -> io.runFraction(fract), io::stop);
  }

  private void runVelocitySetpoint(AngularVelocity velocity) {
    io.runVelocity(velocity);
  }

  private void runPositionSetpoint(Angle position) {
    io.runPosition(position);
  }
}
