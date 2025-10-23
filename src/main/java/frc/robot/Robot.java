package frc.robot;

import edu.wpi.first.wpilibj.TimedRobot;
import frc.robot.subsystems.Controller;

public class Robot extends TimedRobot {

   
    @Override
    public void simulationPeriodic(){
      
      System.out.println(Controller.give_actions());

    }
}
