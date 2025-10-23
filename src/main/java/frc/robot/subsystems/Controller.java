package frc.robot.subsystems;

import java.util.HashMap;
import edu.wpi.first.wpilibj.Joystick;

public class Controller {
    private final static Joystick controller = new Joystick(0); // DualSense = joystick 0
                
            
    private static HashMap<String,Double> map_action(double leftY, double rightY, double leftX, double rightX){
        double deadzone = 0.2;
        HashMap<String, Double> actions = new HashMap<>();

        // Forward/backward
        if (leftY > deadzone) {
            actions.put("forward", leftY);
        }if (leftY < -deadzone) {
            actions.put("backward",leftY);
        } 

        // Left/right
        if (leftX > deadzone) {
            actions.put("right",leftX);
        } if (leftX < -deadzone) {
            actions.put("left",leftX);
        } 


        if(rightX > deadzone){
            actions.put("turn_right", rightX);
        } if(rightX < -deadzone){
            actions.put("turn_left", rightX);
        }

        return actions;
    }
    
    
    
    public static HashMap<String, Double> give_actions(){
        double leftY = -controller.getRawAxis(1); 
        double rightY = -controller.getRawAxis(4);
        double leftX = controller.getRawAxis(0);
        double rightX = controller.getRawAxis(3); 
    
        return map_action(leftY, rightY, leftX, rightX);
        

    }
}
