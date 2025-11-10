/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.productsalesapp;

import javax.swing.SwingUtilities;

/**
 * Main class to launch the Product Sales GUI application.
 * 
 * @author zaaki
 */
public class ProductSalesApp {

    public static void main(String[] args) {
        // Launch the GUI safely on the Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            new ProductSalesGUI().setVisible(true);
        });
    }
}

