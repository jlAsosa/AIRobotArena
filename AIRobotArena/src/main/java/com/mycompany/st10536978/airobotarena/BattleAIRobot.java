/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.st10536978.airobotarena;

/**
 *
 * @author HP.VICTUS
 */
public class BattleAIRobot {
    private int battlesFought;
    private int battlesWon;
    private int battlesLost;
    
        /**
     * @return the battlesFought
     */
    public int getBattlesFought() {
        return battlesFought;
    }

    /**
     * @param battlesFought the battlesFought to set
     */
    public void setBattlesFought(int battlesFought) {
        this.battlesFought = battlesFought;
    }

    /**
     * @return the battlesWon
     */
    public int getBattlesWon() {
        return battlesWon;
    }

    /**
     * @param battlesWon the battlesWon to set
     */
    public void setBattlesWon(int battlesWon) {
        this.battlesWon = battlesWon;
    }

    /**
     * @return the battlesLost
     */
    public int getBattlesLost() {
        return battlesLost;
    }

    /**
     * @param battlesLost the battlesLost to set
     */
    public void setBattlesLost(int battlesLost) {
        this.battlesLost = battlesLost;
    }
 
    
    public double getWinRate() {

        if (battlesFought==0) {
            return 0.0;
        }
        return((double) battlesWon / battlesFought)*100;
    }
    
    public void recordBattle(boolean didWin) {
            battlesFought++;
        if (didWin) {
            battlesWon++;
        }else {
            battlesLost++;
        }
        
    }
}
