/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package FoodIntake;

import FoodGoals.FoodGoals;

/**
 *
 * @author izzed
 */
public class FoodIntake extends FoodGoals{
    public static void main(String [] args){
    FoodIntakeGUI myFoodIntakeGUI= new FoodIntakeGUI();
    myFoodIntakeGUI.setVisible(true);
    
    
}
    private String meals3;
    private double protein3;
    private double calories3;
    private int count1;
    
    public FoodIntake(){
    meals3="";
    protein3=0.00;
    calories3=0.00;
    count1=0;
    
}
    
    
    public String getMeals3() {
        return meals3;
    }

    public void setMeals3(String meals3) {
        this.meals3 = meals3;
    }

    public double getProtein3() {
        return protein3;
    }

    public void setProtein3(double protein3) {
        this.protein3 = protein3;
    }

    public double getCalories3() {
        return calories3;
    }

    public void setCalories3(double calories3) {
        this.calories3 = calories3;
    }

    public int getCount1() {
        return count1;
    }

    public void setCount1(int count1) {
        this.count1 = count1;
    }
    
    
    
    
    
    
    
    
    
    
    
    
}
