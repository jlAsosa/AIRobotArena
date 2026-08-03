/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.st10536978.airobotarena;

/**
 *
 * 
 * @author HP.VICTUS
 */
public class AIRobotArena {

    public static void main(String[] args) {
   AIRobot robot1 = new AIRobot();
    robot1.setModelName("AIVA-7");
    robot1.setBatteryLife(24);
    robot1.setManufacturer("NeuroTech AI Systems");
    
    
    BattleAIRobot robot2= new BattleAIRobot();
    robot2.setModelName("GLADIUS-X");
    robot2.setBatteryLife(10);
    robot2.setManufacturer("Cybercore Robosticts");
    
    
    robot2.recordBattle (true);
    robot2.recordBattle (false);
    robot2.recordBattle (true);
    robot2.recordBattle (true);
    robot2.recordBattle (false);
    
    
        System.out.println(robot1.getModelName()+
                " is a utility AI Robot by " + robot1.getManufacturer()+" With " 
                + robot1.getBatteryLife()+ " hours battery Life. ") ;
        
        
        System.out.println(robot2.getModelName()+ " is a battle AI robot by " 
                + robot2.getManufacturer() + " with " 
                + robot2.getBatteryLife() + " hours battery life.");
        
        System.out.println(robot2.getModelName()+ " has fought " + robot2.getBattlesFought() + " battles, winning " + robot2.getBattlesWon() + " and losing " + robot2.getBattlesLost() + ".");
        
        System.out.println(" Win rate : " + String.format("%.2t",robot2.getWinRate() + " "));
}
}
