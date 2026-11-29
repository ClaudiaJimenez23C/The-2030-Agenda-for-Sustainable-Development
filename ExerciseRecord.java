/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ExerciseRecord;

/**
 *
 * @author claudia
 */
public class ExerciseRecord {
    public static void main(String [] args){
    ExerciseRecordGUI myExerciseRecordGUI= new ExerciseRecordGUI();
    myExerciseRecordGUI.setVisible(true);
    }
    boolean swimming;
    boolean cycling;
    boolean running;
    boolean walking;
    double milesDone;

    public ExerciseRecord(){
        swimming=false;
        cycling=false;
        running=false;
        walking=false;
        milesDone=0.00;
    }

    public boolean isSwimming() {
        return swimming;
    }

    public void setSwimming(boolean swimming) {
        this.swimming = swimming;
    }

    public boolean isCycling() {
        return cycling;
    }

    public void setCycling(boolean cycling) {
        this.cycling = cycling;
    }

    public boolean isRunning() {
        return running;
    }

    public void setRunning(boolean running) {
        this.running = running;
    }

    public boolean isWalking() {
        return walking;
    }

    public void setWalking(boolean walking) {
        this.walking = walking;
    }

    public double getMilesDone() {
        return milesDone;
    }

    public void setMilesDone(double milesDone) {
        this.milesDone = milesDone;
    }

    Object getMiles() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
