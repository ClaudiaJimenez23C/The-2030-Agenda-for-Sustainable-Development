/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package Recipe;
import java.io.FileWriter;
import java.io.IOException;
import javax.swing.JOptionPane;

/**
 *
 * @author izzed
 */
public class RecipeGUI extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(RecipeGUI.class.getName());
    
    private String[] recipes = {
        "Please tick at least one ingredient!",
        "SCRAMBLED EGGS\nIngredients: eggs, butter, salt\nMethod: Beat the eggs, cook in butter on low heat for 3 minutes, stirring.",
        "ROAST POTATOES\nIngredients: potatoes, oil, salt\nMethod: Chop, toss in oil and salt, roast at 200C for 40 minutes.",
        "SPANISH OMELETTE\nIngredients: potatoes, eggs, oil, salt\nMethod: Fry sliced potatoes for 15 minutes, add beaten eggs, cook 8 minutes, flip once.",
        "GARLIC BREAD\nIngredients: bread, butter, garlic\nMethod: Spread garlic butter on the bread and bake at 200C for 10 minutes.",
        "FRENCH TOAST\nIngredients: bread, eggs, butter\nMethod: Dip the bread in beaten egg and fry in butter 2 minutes each side.",
        "CRISPY POTATO SANDWICH\nIngredients: potatoes, bread, oil, salt\nMethod: Fry thin potato slices for 8 minutes and put them in toasted bread.",
        "BREAKFAST SANDWICH\nIngredients: potatoes, eggs, bread, oil\nMethod: Fry diced potatoes for 12 minutes, fry an egg, put both in toasted bread.",
        "SEASONED MINCE\nIngredients: mince, onion, salt, pepper\nMethod: Fry the onion for 5 minutes, add the mince and cook for 10 minutes.",
        "MINCE SCRAMBLE\nIngredients: mince, eggs, onion, oil\nMethod: Fry the mince and onion for 10 minutes, stir in beaten eggs for 3 minutes.",
        "MINCE AND POTATO HASH\nIngredients: mince, potatoes, onion, oil\nMethod: Boil diced potatoes for 5 minutes, then fry with the mince and onion for 15 minutes.",
        "HASH WITH FRIED EGG\nIngredients: mince, potatoes, eggs, onion, oil\nMethod: Make the mince and potato hash and top with a fried egg.",
        "MINCE TOASTIE\nIngredients: mince, bread, onion, butter\nMethod: Fry the mince and onion, put between buttered bread and toast in a pan.",
        "MEATBALLS\nIngredients: mince, egg, bread, onion, salt\nMethod: Mix the mince, egg, breadcrumbs and grated onion, roll into balls, bake at 200C for 20 minutes.",
        "MINCE AND MASH WITH GARLIC TOAST\nIngredients: mince, potatoes, bread, onion, butter, garlic\nMethod: Boil and mash the potatoes, fry the mince and onion, serve with garlic toast.",
        "MEATLOAF WITH ROAST POTATOES\nIngredients: mince, egg, bread, potatoes, onion, oil\nMethod: Mix mince, egg, breadcrumbs and onion into a loaf, bake with chopped potatoes at 200C for 50 minutes.",
        "ROASTED VEGETABLES\nIngredients: vegetables, oil, garlic, salt\nMethod: Chop, toss in oil, garlic and salt, roast at 200C for 25 minutes.",
        "VEGETABLE OMELETTE\nIngredients: eggs, vegetables, butter, salt\nMethod: Fry the vegetables for 5 minutes, add beaten eggs, cook 3 minutes and fold.",
        "POTATO AND VEGETABLE TRAY BAKE\nIngredients: potatoes, vegetables, oil, garlic, salt\nMethod: Chop, toss in oil, roast together at 200C for 40 minutes.",
        "POTATO AND VEGETABLE FRITTATA\nIngredients: potatoes, vegetables, eggs, oil\nMethod: Fry potatoes and vegetables for 15 minutes, pour over beaten eggs, bake at 180C for 15 minutes.",
        "VEGETABLE BRUSCHETTA\nIngredients: bread, vegetables, oil, garlic\nMethod: Saute the vegetables with garlic for 8 minutes and spoon onto toasted bread.",
        "EGG AND VEGETABLE TOAST\nIngredients: bread, eggs, vegetables, butter\nMethod: Saute the vegetables for 6 minutes, fry the eggs, put both on toast.",
        "POTATO AND VEGETABLE SOUP\nIngredients: potatoes, vegetables, bread, onion, water, oil\nMethod: Fry the onion, add chopped potatoes, vegetables and water, simmer 25 minutes, blend, serve with bread.",
        "FRITTATA WITH TOAST\nIngredients: potatoes, vegetables, eggs, bread, oil\nMethod: Fry potatoes and vegetables, pour over beaten eggs, cook 8 minutes, serve with toast.",
        "MINCE AND VEGETABLE STIR-FRY\nIngredients: mince, vegetables, garlic, oil\nMethod: Fry the mince for 8 minutes, add garlic and vegetables, stir-fry 8 minutes.",
        "MINCE AND VEGETABLE SCRAMBLE\nIngredients: mince, vegetables, eggs, oil\nMethod: Fry the mince and vegetables for 10 minutes, stir in beaten eggs for 3 minutes.",
        "SHEPHERD'S PIE\nIngredients: mince, vegetables, potatoes, onion, butter\nMethod: Mash boiled potatoes with butter, fry the mince, onion and vegetables, top with mash, bake at 200C for 25 minutes.",
        "VEGGIE HASH WITH FRIED EGG\nIngredients: mince, potatoes, vegetables, eggs, onion, oil\nMethod: Fry the mince, onion, vegetables and parboiled potatoes for 20 minutes, top with a fried egg.",
        "BOLOGNESE ON TOAST\nIngredients: mince, vegetables, bread, onion, garlic, oil\nMethod: Brown the mince and onion, add vegetables and garlic, simmer 15 minutes, serve on toast.",
        "VEGGIE MEATBALLS\nIngredients: mince, vegetables, egg, bread, salt\nMethod: Mix the mince, grated vegetables, egg and breadcrumbs, roll into balls, bake at 200C for 20 minutes.",
        "COTTAGE PIE WITH GARLIC BREAD\nIngredients: mince, vegetables, potatoes, bread, onion, butter, garlic\nMethod: Make the mince and vegetables, top with mash, bake 25 minutes, serve with garlic bread.",
        "VEGGIE MEATLOAF WITH ROAST POTATOES\nIngredients: mince, vegetables, egg, bread, potatoes, onion, oil\nMethod: Mix mince, grated vegetables, egg and breadcrumbs into a loaf, bake with chopped potatoes at 200C for 50 minutes."
    };
    /**
     * Creates new form RecipeGUI
     */
    public RecipeGUI() {
        initComponents();
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        IngredientsLabel = new javax.swing.JLabel();
        eggsLabel = new javax.swing.JLabel();
        potatoLabel = new javax.swing.JLabel();
        breadLabel = new javax.swing.JLabel();
        minceLabel = new javax.swing.JLabel();
        vegetablesLabel = new javax.swing.JLabel();
        eggsCheckBox = new javax.swing.JCheckBox();
        potatoCheckBox = new javax.swing.JCheckBox();
        breadChechBox = new javax.swing.JCheckBox();
        minceCheckBox = new javax.swing.JCheckBox();
        vegetablesCheckBox = new javax.swing.JCheckBox();
        submitButton = new javax.swing.JToggleButton();
        resetButtom = new javax.swing.JButton();
        returnButtom = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        IngredientsLabel.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        IngredientsLabel.setText("Select Ingredients ");

        eggsLabel.setText("Eggs");

        potatoLabel.setText("Potato");

        breadLabel.setText("Bread");

        minceLabel.setText("Mince");

        vegetablesLabel.setText("Vegetables");

        submitButton.setText("Submit");
        submitButton.addActionListener(this::submitButtonActionPerformed);

        resetButtom.setText("Reset");
        resetButtom.addActionListener(this::resetButtomActionPerformed);

        returnButtom.setText("Return");
        returnButtom.addActionListener(this::returnButtomActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(0, 107, Short.MAX_VALUE)
                .addComponent(IngredientsLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 191, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(102, 102, 102))
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(submitButton, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(vegetablesLabel, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 86, Short.MAX_VALUE)
                            .addComponent(eggsLabel, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addComponent(potatoLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(breadLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(minceLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(57, 57, 57)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(minceCheckBox)
                            .addComponent(breadChechBox)
                            .addComponent(potatoCheckBox)
                            .addComponent(eggsCheckBox)
                            .addComponent(vegetablesCheckBox)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(26, 26, 26)
                        .addComponent(resetButtom, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(42, 42, 42)
                        .addComponent(returnButtom, javax.swing.GroupLayout.PREFERRED_SIZE, 88, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(IngredientsLabel)
                .addGap(28, 28, 28)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(eggsLabel)
                    .addComponent(eggsCheckBox))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(potatoLabel)
                    .addComponent(potatoCheckBox))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(breadLabel)
                    .addComponent(breadChechBox))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(minceLabel)
                    .addComponent(minceCheckBox))
                .addGap(27, 27, 27)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(vegetablesCheckBox)
                    .addComponent(vegetablesLabel))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(submitButton)
                    .addComponent(resetButtom)
                    .addComponent(returnButtom))
                .addContainerGap(17, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void submitButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_submitButtonActionPerformed
                                                     
        int code = 0;
        if (eggsCheckBox.isSelected())       code = code + 1;
        if (potatoCheckBox.isSelected())     code = code + 2;
        if (breadChechBox.isSelected())      code = code + 4;
        if (minceCheckBox.isSelected())      code = code + 8;
        if (vegetablesCheckBox.isSelected()) code = code + 16;

        String recipe = recipes[code];

        JOptionPane.showMessageDialog(null, recipe);

        if (code != 0) {
            try {
                FileWriter writer = new FileWriter("recipes.txt", true);
                writer.write(recipe + "\n\n");
                writer.close();
            } catch (IOException e) {
                JOptionPane.showMessageDialog(null, "Error writing to file!");
            }
        }
   

    }//GEN-LAST:event_submitButtonActionPerformed

    private void resetButtomActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_resetButtomActionPerformed
        eggsCheckBox.setSelected(false);
        potatoCheckBox.setSelected(false);
        breadChechBox.setSelected(false);
        minceCheckBox.setSelected(false);
        vegetablesCheckBox.setSelected(false);
    
    }//GEN-LAST:event_resetButtomActionPerformed

    private void returnButtomActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_returnButtomActionPerformed
        FoodSection.FoodSectionGUI back = new FoodSection.FoodSectionGUI();
        back.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_returnButtomActionPerformed
                                      
    
     // @param args the command line arguments
     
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

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new RecipeGUI().setVisible(true));
    }


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel IngredientsLabel;
    private javax.swing.JCheckBox breadChechBox;
    private javax.swing.JLabel breadLabel;
    private javax.swing.JCheckBox eggsCheckBox;
    private javax.swing.JLabel eggsLabel;
    private javax.swing.JCheckBox minceCheckBox;
    private javax.swing.JLabel minceLabel;
    private javax.swing.JCheckBox potatoCheckBox;
    private javax.swing.JLabel potatoLabel;
    private javax.swing.JButton resetButtom;
    private javax.swing.JButton returnButtom;
    private javax.swing.JToggleButton submitButton;
    private javax.swing.JCheckBox vegetablesCheckBox;
    private javax.swing.JLabel vegetablesLabel;
    // End of variables declaration//GEN-END:variables
}
