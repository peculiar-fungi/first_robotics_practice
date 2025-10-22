package frc.robot.subsystems;

import edu.wpi.first.wpilibj.drive.DifferentialDrive;
import edu.wpi.first.wpilibj.motorcontrol.PWMSparkMax;
import edu.wpi.first.wpilibj.simulation.PWMSim;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Drivetrain extends SubsystemBase {
    private final PWMSparkMax leftMotor = new PWMSparkMax(0);
    private final PWMSparkMax rightMotor = new PWMSparkMax(1);
    private final DifferentialDrive drive = new DifferentialDrive(leftMotor, rightMotor);

    // Simulated motor outputs
    private final PWMSim leftMotorSim = new PWMSim(0);
    private final PWMSim rightMotorSim = new PWMSim(1);

    public Drivetrain() {
        rightMotor.setInverted(true);
    }

    public void arcadeDrive(double fwd, double rot) {
        drive.arcadeDrive(fwd, rot);
    }

    @Override
    public void simulationPeriodic() {
        // Print simulated motor outputs every frame
        System.out.printf("Left: %.2f, Right: %.2f%n",
            leftMotorSim.getSpeed(), rightMotorSim.getSpeed());
    }
}


