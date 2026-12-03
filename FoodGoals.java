/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package FoodGoals;

import FoodSection.FoodSection;

/**
 *
 * @author izzed
 */
public class FoodGoals extends FoodSection{
    public static void main(String [] args){
    FoodGoalsGUI myFoodGoalsGUI= new FoodGoalsGUI();
    myFoodGoalsGUI.setVisible(true);
    }
    
    private int meals1;
    private double protein1;
    private double calories1;
    
    public FoodGoals(){
        meals1=0;
        protein1=0.00;
        calories1=0.00;
    }

    public int getMeals1() {
        return meals1;
    }

    public void setMeals1(int meals1) {
        this.meals1 = meals1;
    }

    public double getProtein1() {
        return protein1;
    }

    public void setProtein1(double protein1) {
        this.protein1 = protein1;
    }

    public double getCalories1() {
        return calories1;
    }

    public void setCalories1(double calories1) {
        this.calories1 = calories1;
    }
    
    

}
