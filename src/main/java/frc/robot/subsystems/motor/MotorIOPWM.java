package frc.robot.subsystems.motor;

import edu.wpi.first.units.measure.Voltage;
import edu.wpi.first.wpilibj.motorcontrol.PWMSparkMax;
import org.littletonrobotics.junction.Logger;

// Output-only PWM motor.
public class MotorIOPWM implements MotorIO {
  private final PWMSparkMax spark;

  public MotorIOPWM(int channel) {
    spark = new PWMSparkMax(channel);
  }

  @Override
  public void runVoltage(Voltage volts) {
    spark.setVoltage(volts);
    System.out.println("Output!");
  }

  @Override
  public void runFraction(double fraction) {
    spark.set(fraction);
    Logger.recordOutput("OutputFraction", fraction);
  }

  @Override
  public void stop() {
    spark.stopMotor();
  }
}
