/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.st10536978.airobotarena;

/**
 *
 * @author HP.VICTUS
 */
public class AIRobot {
    private String modelName;
       
       private int batteryLife;
       
       private String manufacturer;
        
       /**
     * @return the modelName
     */
    public String getModelName() {
        return modelName;
    }

    /**
     * @param modelName the modelName to set
     */
    public void setModelName(String modelName) {
        this.modelName = modelName;
    }

    /**
     * @return the batteryLife
     */
    public int getBatteryLife() {
        return batteryLife;
    }

    /**
     * @param batteryLife the batteryLife to set
     */
    public void setBatteryLife(int batteryLife) {
        this.batteryLife = batteryLife;
    }

    /**
     * @return the manufacturer
     */
    public String getManufacturer() {
        return manufacturer;
    }

    /**
     * @param manufacturer the manufacturer to set
     */
    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    } 
}
