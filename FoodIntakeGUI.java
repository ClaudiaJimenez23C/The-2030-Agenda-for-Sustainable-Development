/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package FoodIntake;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import java.util.Scanner;
/**
 *
 * @author izzed
 */
public class FoodIntakeGUI extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FoodIntakeGUI.class.getName());

    
private ArrayList<String> foodRecord = new ArrayList<>();
private ArrayList<Double> proteinRecord = new ArrayList<>();
private ArrayList<Double> caloriesRecord = new ArrayList<>();


public String goalMessage() {
    return "Your daily food goals";
}
    public FoodIntakeGUI() {
        initComponents();
          TheIntake();
    }

    
  
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        meals2 = new javax.swing.JComboBox<>();
        mealLabel = new javax.swing.JLabel();
        gramsOfProteinLabel = new javax.swing.JLabel();
        protein2 = new javax.swing.JTextField();
        caloriesLabel = new javax.swing.JLabel();
        calories2 = new javax.swing.JTextField();
        addMeal = new javax.swing.JToggleButton();
        display = new javax.swing.JButton();
        dailyResultsTopic = new javax.swing.JLabel();
        search = new javax.swing.JButton();
        delete = new javax.swing.JButton();
        returnButtom = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        meals2.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Breakfast", "Brunch", "Lunch ", "Snacks", "Dinner", "Other", " " }));
        meals2.addActionListener(this::meals2ActionPerformed);

        mealLabel.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        mealLabel.setText("Choose a meal");

        gramsOfProteinLabel.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        gramsOfProteinLabel.setText("Grams of Protein");

        caloriesLabel.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        caloriesLabel.setText("Calories");

        addMeal.setText("Add meal");
        addMeal.addActionListener(this::addMealActionPerformed);

        display.setText("Display Result");
        display.addActionListener(this::displayActionPerformed);

        dailyResultsTopic.setText("       Daily Results");

        search.setText("Search");
        search.addActionListener(this::searchActionPerformed);

        delete.setText("Delete");
        delete.addActionListener(this::deleteActionPerformed);

        returnButtom.setText("Return");
        returnButtom.addActionListener(this::returnButtomActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(39, 39, 39)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(caloriesLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(gramsOfProteinLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(mealLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(meals2, 0, 133, Short.MAX_VALUE)
                    .addComponent(protein2)
                    .addComponent(calories2))
                .addGap(87, 87, 87))
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(129, 129, 129)
                        .addComponent(dailyResultsTopic, javax.swing.GroupLayout.PREFERRED_SIZE, 121, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(22, 22, 22)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(search, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(addMeal, javax.swing.GroupLayout.DEFAULT_SIZE, 129, Short.MAX_VALUE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(display, javax.swing.GroupLayout.PREFERRED_SIZE, 131, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(delete, javax.swing.GroupLayout.PREFERRED_SIZE, 131, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(returnButtom)))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(11, 11, 11)
                .addComponent(dailyResultsTopic)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(meals2, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(mealLabel))
                .addGap(50, 50, 50)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(gramsOfProteinLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(protein2, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(57, 57, 57)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(caloriesLabel)
                    .addComponent(calories2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(addMeal)
                    .addComponent(display))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(delete)
                    .addComponent(search)
                    .addComponent(returnButtom))
                .addGap(0, 6, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    
    
private void TheIntake() {
    File f = new File("foodIntake.txt");
    if (!f.exists()) return;   

    try (java.io.BufferedReader in = new java.io.BufferedReader(new java.io.FileReader(f))) {
        String line;
        while ((line = in.readLine()) != null) {
            String[] parts = line.split(",");
            if (parts.length != 3) continue;  

            foodRecord.add(parts[0]);
            proteinRecord.add(Double.parseDouble(parts[1]));
            caloriesRecord.add(Double.parseDouble(parts[2]));
        }
    } catch (IOException | NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "Could not read saved meals.");
    }
}


private void saveRecords() {
    try (java.io.PrintWriter out = new java.io.PrintWriter(new FileWriter("foodIntake.txt"))) {
        for (int i = 0; i < foodRecord.size(); i++) {
            out.println(foodRecord.get(i) + "," + proteinRecord.get(i) + "," + caloriesRecord.get(i));
        }
    } catch (IOException e) {
        JOptionPane.showMessageDialog(this, "Error saving meals!");
    }
}
    private void meals2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_meals2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_meals2ActionPerformed

    private void addMealActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addMealActionPerformed
        try {
        String meals3= meals2.getSelectedItem().toString();
        double protein3 = Double.parseDouble(protein2.getText());
        double calories3 = Double.parseDouble(calories2.getText());
        
        foodRecord.add(meals3);
        proteinRecord.add(protein3);
        caloriesRecord.add(calories3);
        
        FileWriter writer = new FileWriter("foodIntake.txt", true);
        writer.write(meals3 + "," + protein3 + "," + calories3 + "\n");
        writer.close();
      
        
        JOptionPane.showMessageDialog(null,
                "Meal recorded!\n" +
                "Meals: " + meals3 + "\n" +
                "Protein: " + protein3 + " grams \n" +
                "Calories: " + calories3 );
        
        protein2.setText("");
        calories2.setText("");
       
    } catch (NumberFormatException e) {

    JOptionPane.showMessageDialog(this, "Please enter valid numbers!");
    
} catch (IOException e) {

    JOptionPane.showMessageDialog(this, "Error writing to file!");
}
   
        
    }//GEN-LAST:event_addMealActionPerformed

    private void displayActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_displayActionPerformed
                                        

    double totalCalories = 0.00;
    double totalProtein = 0.00;
    int totalMeals = 0;

    String message = "YOUR DAILY FOOD INTAKE\n\n";

    for (int i = 0; i < foodRecord.size(); i++) {

        message += (i + 1) + ": " + foodRecord.get(i)
                + "\nProtein: " + proteinRecord.get(i) + " grams"
                + "\nCalories: " + caloriesRecord.get(i) + "\n\n";

        totalCalories += caloriesRecord.get(i);
        totalProtein += proteinRecord.get(i);
        totalMeals++;
    }

    message += "TOTAL RESULTS\n";
    message += "Meals: " + totalMeals + "\n";
    message += "Protein: " + totalProtein + " grams\n";
    message += "Calories: " + totalCalories + " kcal\n\n";

    try {
        Scanner reader = new Scanner(new File("foodGoals.txt"));

        reader.nextLine();

        int meals = Integer.parseInt(reader.nextLine().split(": ")[1]);
        double protein = Double.parseDouble(reader.nextLine().split(": ")[1].split(" ")[0]);
        double calories = Double.parseDouble(reader.nextLine().split(": ")[1].split(" ")[0]);

        reader.close();

        message += "DAILY GOAL RESULTS\n";

        if (totalMeals >= meals &&
            totalProtein >= protein &&
            totalCalories >= calories) {

            message += "Congratulations! You have reached your daily goals!";

        } else {

            message += "You haven't reached your daily goals yet.";
        }

    } catch (IOException e) {
        message += "Please set your food goals first!";
    }

    JOptionPane.showMessageDialog(this, message);


    }//GEN-LAST:event_displayActionPerformed

    private void searchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_searchActionPerformed
        String searchMeal= JOptionPane.showInputDialog("Please enter the meal you wish to search");
        
        for(int i=0; i<foodRecord.size();i =i+1){
            if(searchMeal.trim().equalsIgnoreCase(foodRecord.get(i).trim())){
                JOptionPane.showMessageDialog(null,"Meal " + foodRecord.get(i) + " Protein " + proteinRecord.get(i) + " Calories " + caloriesRecord.get(i));
            }
            
            
        }
    }//GEN-LAST:event_searchActionPerformed

    private void deleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteActionPerformed
                                    
        if(foodRecord.size()==0){
            JOptionPane.showMessageDialog(null,"There is no record to delete at this time");
        }
        else {
            String message="";
            for (int i = 0; i < foodRecord.size(); i++) {
                message += (i+1) + ": " + foodRecord.get(i) + " Protein " + proteinRecord.get(i) + " calories " + caloriesRecord.get(i) + "\n";
            }

            String input = JOptionPane.showInputDialog(message + "\nEnter the number of the meal you want to delete");

            if (input == null) {
                return;   
            }

            try {
                int number = Integer.parseInt(input.trim());

                if (number < 1 || number > foodRecord.size()) {
                    JOptionPane.showMessageDialog(null,"That number is not in the list");
                }
                else {
                    foodRecord.remove(number - 1);
                    proteinRecord.remove(number - 1);
                    caloriesRecord.remove(number - 1);
                    JOptionPane.showMessageDialog(null,"Meal " + number + " has been deleted");
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null,"Please enter a valid number!");
            }
        }
    
        
    }//GEN-LAST:event_deleteActionPerformed

    private void returnButtomActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_returnButtomActionPerformed
FoodSection.FoodSectionGUI back = new FoodSection.FoodSectionGUI();
        back.setVisible(true);        // TODO add your handling code here:
    }//GEN-LAST:event_returnButtomActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        
        java.awt.EventQueue.invokeLater(() -> new FoodIntakeGUI().setVisible(true));
    
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JToggleButton addMeal;
    private javax.swing.JTextField calories2;
    private javax.swing.JLabel caloriesLabel;
    private javax.swing.JLabel dailyResultsTopic;
    private javax.swing.JButton delete;
    private javax.swing.JButton display;
    private javax.swing.JLabel gramsOfProteinLabel;
    private javax.swing.JLabel mealLabel;
    private javax.swing.JComboBox<String> meals2;
    private javax.swing.JTextField protein2;
    private javax.swing.JButton returnButtom;
    private javax.swing.JButton search;
    // End of variables declaration//GEN-END:variables
}
  

