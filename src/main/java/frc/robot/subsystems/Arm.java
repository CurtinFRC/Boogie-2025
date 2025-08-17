package frc.robot.subsystems;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;
public class Arm extends SubsystemBase{
    SparkMax motor;

    public Arm() {
        motor = new SparkMax(3, MotorType.kBrushless);
    }

    public Command armRunVoltage(double voltage) {
        return run(() -> motor.setVoltage(voltage));
    }

    public Command armUp() {
        return armRunVoltage(4);
    }

    public Command armDown() {
        return armRunVoltage(-4);
    }

    public Command armStop() {
        return armRunVoltage(0)
    }
}
