package frc.robot.subsystems;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

import com.revrobotics.RelativeEncoder;
import com.revrobotics.spark.SparkMax;
import edu.wpi.first.math.controller.PIDController;
import com.revrobotics.spark.SparkLowLevel.MotorType;
public class Arm extends SubsystemBase{
    private final SparkMax motor;
    private final RelativeEncoder encoder;
    private final double base_position;
    private final PIDController pid;

    public Arm() {
        motor = new SparkMax(3, MotorType.kBrushless);
        encoder = motor.getAlternateEncoder();  
        base_position = encoder.getPosition();
        pid = new PIDController(0.05, 0.0, 0.0);
    }

    public void goToPosition(double desiredPosition) {
        double currentPosition = encoder.getPosition() - base_position;
        double output = pid.calculate(currentPosition, desiredPosition);
        output = Math.max(-1.0, Math.min(1.0, output));
        armRunVoltage(output);
    }

    public Command armRunVoltage(double voltage) {
        return run(() -> motor.setVoltage(voltage));
    }

    public Command armUp() {
        return run(() -> goToPosition(0)).withName("ArmUp");
    }

    public Command armIntake() {
        return run(() -> goToPosition(0)).withName("ArmDownToIntake");
    }

    public Command armOutake() {
        return run(() -> goToPosition(0)).withName("ArmDownToOutake");
    }

    public Command armIdle() {
        return run(() -> goToPosition(0)).withName("ArmIdle");
    }

    @Override
    public void periodic() {}
}
