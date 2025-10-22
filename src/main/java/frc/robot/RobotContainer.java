package frc.robot;

import edu.wpi.first.wpilibj.Joystick;

public class RobotContainer {
    private final Joystick controller = new Joystick(0);

    public RobotContainer() {
        configureBindings();
    }

    private void configureBindings() {
        // Example: use left stick for driving
        double forward = -controller.getRawAxis(1); // Left Y
        double turn = controller.getRawAxis(4);     // Right X
        System.out.println("forward: "+forward);
        System.out.println("turn: "+turn);

    }
}
