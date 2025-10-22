package frc.robot.subsystems;

import edu.wpi.first.wpilibj.Joystick;

public class Controller {
    private final static Joystick controller = new Joystick(0); // DualSense = joystick 0
                
            
    private static String map_action(double leftY, double rightY, double leftX, double rightX){
        double deadzone = 0.1; // ignore small stick movements
        String action = "";

        // Forward/backward
        if (leftY > deadzone) {
            action += "forward";
        } else if (leftY < -deadzone) {
            action += "backward";
        }

        // Left/right
        if (leftX > deadzone) {
            if (!action.isEmpty()) action += "_";
            action += "right";
        } else if (leftX < -deadzone) {
            if (!action.isEmpty()) action += "_";
            action += "left";
        }


        if(rightX > deadzone){
            if (!action.isEmpty()) action += "_";
            action += "turn_right";

        }
        if(rightX < -deadzone){
            if (!action.isEmpty()) action += "_";
            action += "turn_left";

        }
        if (action.isEmpty()) action = "idle";

        return action;
    }
    
    
    
    public static String give_actions(){
        double leftY = -controller.getRawAxis(1); 
        double rightY = -controller.getRawAxis(4);
        double leftX = controller.getRawAxis(0);
        double rightX = controller.getRawAxis(3); 
    
        return map_action(leftY, rightY, leftX, rightX);
        

    }
}
