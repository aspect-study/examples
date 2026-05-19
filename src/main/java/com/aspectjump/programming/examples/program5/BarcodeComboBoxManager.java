package com.aspectjump.programming.examples.program5;

import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;

public class BarcodeComboBoxManager extends JFrame {
    /**
	 * 
	 */
	private static final long serialVersionUID = -1524513617065531925L;
	private JComboBox<String> barcodeComboBox;
    private JTextField barcodeField;
    private Map<String, String> barcodeMap;

    public BarcodeComboBoxManager() {
        super("Barcode Manager");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        // Initialize the barcode map
        barcodeMap = new HashMap<>();
        
        // Create components
        barcodeComboBox = new JComboBox<>();
        barcodeField = new JTextField(15);
        JButton addButton = new JButton("Add Barcode");
        JButton removeButton = new JButton("Remove Selected");
        
        // Layout setup
        setLayout(new BorderLayout(10, 10));
        
        // Create input panel
        JPanel inputPanel = new JPanel();
        inputPanel.add(new JLabel("Barcode:"));
        inputPanel.add(barcodeField);
        inputPanel.add(addButton);
        
        // Create combo box panel
        JPanel comboPanel = new JPanel();
        comboPanel.add(new JLabel("Stored Barcodes:"));
        comboPanel.add(barcodeComboBox);
        comboPanel.add(removeButton);
        
        // Add panels to frame
        add(inputPanel, BorderLayout.NORTH);
        add(comboPanel, BorderLayout.CENTER);
        
        // Add button action
        addButton.addActionListener(e -> {
            String barcode = barcodeField.getText().trim();
            if (!barcode.isEmpty()) {
                // Add to map and combo box
                String displayText = "Barcode: " + barcode;
                barcodeMap.put(displayText, barcode);
                barcodeComboBox.addItem(displayText);
                barcodeField.setText("");
                JOptionPane.showMessageDialog(this, 
                    "Barcode added successfully!", 
                    "Success", 
                    JOptionPane.INFORMATION_MESSAGE);
            }
        });
        
        // Remove button action
        removeButton.addActionListener(e -> {
            String selectedItem = (String) barcodeComboBox.getSelectedItem();
            if (selectedItem != null) {
                barcodeMap.remove(selectedItem);
                barcodeComboBox.removeItem(selectedItem);
                JOptionPane.showMessageDialog(this, 
                    "Barcode removed successfully!", 
                    "Success", 
                    JOptionPane.INFORMATION_MESSAGE);
            }
        });
        
        // ComboBox selection listener
        barcodeComboBox.addActionListener(e -> {
            String selectedItem = (String) barcodeComboBox.getSelectedItem();
            if (selectedItem != null) {
                String barcode = barcodeMap.get(selectedItem);
                barcodeField.setText(barcode);
            }
        });
        
        // Final frame setup
        pack();
        setLocationRelativeTo(null);
    }
    
    // Method to get selected barcode
    public String getSelectedBarcode() {
        String selectedItem = (String) barcodeComboBox.getSelectedItem();
        return selectedItem != null ? barcodeMap.get(selectedItem) : null;
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            BarcodeComboBoxManager manager = new BarcodeComboBoxManager();
            manager.setVisible(true);
        });
    }
}