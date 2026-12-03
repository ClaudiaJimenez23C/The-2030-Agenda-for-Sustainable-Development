/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package FoodGoals;
import java.io.FileNotFoundException;
import java.io.IOException;


import FoodIntake.FoodIntakeGUI;
import java.io.FileWriter;
import javax.swing.JOptionPane;

/**
 *
 * @author izzed
 */
public class FoodGoalsGUI extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FoodGoalsGUI.class.getName());
   
    
   

    
    public FoodGoalsGUI() {
        initComponents();
        TheGoals();
        
    }

    private void TheGoals(){
        java.io.File f = new java.io.File("foodGoals.txt");
           if (!f.exists()) return; 
            try (java.io.BufferedReader in = new java.io.BufferedReader(new java.io.FileReader(f))) {
        in.readLine();                      
        String meals = in.readLine();       
        String protein = in.readLine();     
        String calories = in.readLine();    

        meals1.setText(meals.replace("Meals per day: ", "").trim());
        protein1.setText(protein.replace("Protein per day: ", "").replace(" grams", "").trim());
        calories1.setText(calories.replace("Calories per day: ", "").replace(" kcal", "").trim());
    } catch (IOException | NullPointerException e) {
        JOptionPane.showMessageDialog(this, "Could not read saved goals.");
    }

}
  
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        resetButton = new javax.swing.JButton();
        dailyGoalsHeader = new javax.swing.JLabel();
        numberOfMealsLabel = new javax.swing.JLabel();
        gramsOfProteinLabel = new javax.swing.JLabel();
        caloriesLabel = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        meals1 = new javax.swing.JTextPane();
        jScrollPane2 = new javax.swing.JScrollPane();
        protein1 = new javax.swing.JTextPane();
        caloriesText = new javax.swing.JScrollPane();
        calories1 = new javax.swing.JTextPane();
        addGoalButton = new javax.swing.JButton();
        returnbutt = new javax.swing.JButton();

        resetButton.setText("Reset");
        resetButton.addActionListener(this::resetButtonActionPerformed);

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        dailyGoalsHeader.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        dailyGoalsHeader.setText("Daily Goals");

        numberOfMealsLabel.setText("Number of meals per day");

        gramsOfProteinLabel.setText("Grams of Protein");

        caloriesLabel.setText("Calories");

        jScrollPane1.setViewportView(meals1);

        jScrollPane2.setViewportView(protein1);

        caloriesText.setViewportView(calories1);

        addGoalButton.setText("Add Goal");
        addGoalButton.addActionListener(this::addGoalButtonActionPerformed);

        returnbutt.setText("Return");
        returnbutt.addActionListener(this::returnbuttActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(129, 129, 129)
                        .addComponent(dailyGoalsHeader, javax.swing.GroupLayout.PREFERRED_SIZE, 129, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(23, 23, 23)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(numberOfMealsLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 144, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(gramsOfProteinLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 121, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(caloriesLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(addGoalButton, javax.swing.GroupLayout.Alignment.TRAILING))
                        .addGap(55, 55, 55)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 138, Short.MAX_VALUE)
                            .addComponent(jScrollPane2)
                            .addComponent(caloriesText)
                            .addComponent(returnbutt))))
                .addContainerGap(40, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addComponent(dailyGoalsHeader)
                .addGap(28, 28, 28)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(numberOfMealsLabel)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(22, 22, 22)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(gramsOfProteinLabel)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(21, 21, 21)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(caloriesText, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(caloriesLabel))
                .addGap(38, 38, 38)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(addGoalButton)
                    .addComponent(returnbutt))
                .addContainerGap(58, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void resetButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_resetButtonActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_resetButtonActionPerformed

    private void addGoalButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addGoalButtonActionPerformed
    try {
            int meals = Integer.parseInt(meals1.getText());
        double protein = Double.parseDouble(protein1.getText());
        double calories = Double.parseDouble(calories1.getText());
        FileWriter writer = new FileWriter("foodGoals.txt");

        writer.write("Daily Nutrition Goals\n");
        writer.write("Meals per day: " + meals + "\n");
        writer.write("Protein per day: " + protein + " grams\n");
        writer.write("Calories per day: " + calories + " kcal\n");

        writer.close();
        JOptionPane.showMessageDialog(null,
                "Your goal is recorded!\n" +
                "Meals: " + meals + " per day\n" +
                "Protein: " + protein + " grams per day\n" +
                "Calories: " + calories + " per day");

      

    } catch (NumberFormatException e) {

    JOptionPane.showMessageDialog(this, "Please enter valid numbers!");

} catch (FileNotFoundException e) {

    JOptionPane.showMessageDialog(this, "File not found!");

} catch (IOException e) {

    JOptionPane.showMessageDialog(this, "Error writing to file!");

}
    

    

    }//GEN-LAST:event_addGoalButtonActionPerformed

    private void returnbuttActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_returnbuttActionPerformed
FoodSection.FoodSectionGUI back = new FoodSection.FoodSectionGUI();
        back.setVisible(true);        // TODO add your handling code here:
    }//GEN-LAST:event_returnbuttActionPerformed
    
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

        
        java.awt.EventQueue.invokeLater(() -> new FoodGoalsGUI().setVisible(true));
    }





    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton addGoalButton;
    private javax.swing.JTextPane calories1;
    private javax.swing.JLabel caloriesLabel;
    private javax.swing.JScrollPane caloriesText;
    private javax.swing.JLabel dailyGoalsHeader;
    private javax.swing.JLabel gramsOfProteinLabel;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTextPane meals1;
    private javax.swing.JLabel numberOfMealsLabel;
    private javax.swing.JTextPane protein1;
    private javax.swing.JButton resetButton;
    private javax.swing.JButton returnbutt;
    // End of variables declaration//GEN-END:variables
}


