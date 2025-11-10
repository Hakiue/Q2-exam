package com.mycompany.productsalesapp;

import javax.swing.*;
import java.awt.*;
import java.io.*;

/**
 * GUI Application for processing product sales data.
 */
public class ProductSalesGUI extends JFrame {

    private JTextArea textArea;
    private JLabel lblYearsProcessed;
    private ProductSales productSales;

    public ProductSalesGUI() {
        // Initialize frame
        setTitle("Product Sales Report");
        setSize(600, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Initialize components
        productSales = new ProductSales();
        textArea = new JTextArea();
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 12)); // Monospaced for table alignment
        textArea.setEditable(false);
        lblYearsProcessed = new JLabel("Years Processed: ");
        JButton btnLoad = new JButton("Load Product Data");
        JButton btnSave = new JButton("Save Product Data");

        // Panel for buttons and label
        JPanel panelBottom = new JPanel();
        panelBottom.add(btnLoad);
        panelBottom.add(btnSave);
        panelBottom.add(lblYearsProcessed);

        // Add menu
        setJMenuBar(createMenuBar());

        // Add components to frame
        add(new JScrollPane(textArea), BorderLayout.CENTER);
        add(panelBottom, BorderLayout.SOUTH);

        // Button listeners
        btnLoad.addActionListener(e -> loadProductData());
        btnSave.addActionListener(e -> saveProductData());
    }

    /**
     * Creates the menu bar with File and Tools menus.
     */
    private JMenuBar createMenuBar() {
        JMenuBar menuBar = new JMenuBar();

        // File Menu
        JMenu fileMenu = new JMenu("File");
        JMenuItem exitItem = new JMenuItem("Exit");
        exitItem.addActionListener(e -> System.exit(0));
        fileMenu.add(exitItem);

        // Tools Menu
        JMenu toolsMenu = new JMenu("Tools");
        JMenuItem loadItem = new JMenuItem("Load Product Data");
        JMenuItem saveItem = new JMenuItem("Save Product Data");
        JMenuItem clearItem = new JMenuItem("Clear");

        loadItem.addActionListener(e -> loadProductData());
        saveItem.addActionListener(e -> saveProductData());
        clearItem.addActionListener(e -> clearData());

        toolsMenu.add(loadItem);
        toolsMenu.add(saveItem);
        toolsMenu.add(clearItem);

        menuBar.add(fileMenu);
        menuBar.add(toolsMenu);

        return menuBar;
    }

    /**
     * Loads product data from memory and displays calculations in a table-style format.
     */
    private void loadProductData() {
        int[][] data = productSales.GetProductSales();
        int total = productSales.GetTotalSales();
        double avg = productSales.GetAverageSales();
        int overLimit = productSales.GetSalesOverlimit();
        int underLimit = productSales.GetSalesUnderlimit();
        int years = productSales.GetProductsProcessed();

        // Column widths
        int yearColWidth = 8;
        int colWidth = 12;
        String[] headers = {"Microphone", "Speakers", "Mixing Desk"};

        StringBuilder sb = new StringBuilder();

        // Header row
        sb.append(String.format("|%" + yearColWidth + "s", "Year"));
        for (String header : headers) {
            int padding = (colWidth - header.length()) / 2;
            sb.append("|");
            sb.append(" ".repeat(padding)).append(header);
            sb.append(" ".repeat(colWidth - padding - header.length()));
        }
        sb.append("|\n");

        // Separator
        sb.append("|").append("-".repeat(yearColWidth));
        for (int i = 0; i < headers.length; i++) {
            sb.append("|").append("-".repeat(colWidth));
        }
        sb.append("|\n");

        // Data rows
        for (int i = 0; i < data.length; i++) {
            String yearLabel = "Year " + (i + 1);
            int paddingYear = (yearColWidth - yearLabel.length()) / 2;
            sb.append("|").append(" ".repeat(paddingYear)).append(yearLabel)
              .append(" ".repeat(yearColWidth - paddingYear - yearLabel.length()));

            for (int j = 0; j < data[i].length; j++) {
                String value = String.valueOf(data[i][j]);
                int padding = (colWidth - value.length()) / 2;
                sb.append("|").append(" ".repeat(padding)).append(value)
                  .append(" ".repeat(colWidth - padding - value.length()));
            }
            sb.append("|\n");
        }

        // Summary
        sb.append("\n");
        sb.append(String.format("%-25s %d%n", "Total Sales:", total));
        sb.append(String.format("%-25s %.2f%n", "Average Sales:", avg));
        sb.append(String.format("%-25s %d%n", "Sales Over Limit (500):", overLimit));
        sb.append(String.format("%-25s %d%n", "Sales Under Limit (500):", underLimit));

        textArea.setText(sb.toString());
        lblYearsProcessed.setText("Years Processed: " + years);
    }

    /**
     * Saves the text area content to data.txt
     */
    private void saveProductData() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("data.txt"))) {
            writer.write(textArea.getText());
            JOptionPane.showMessageDialog(this, "Data saved to data.txt successfully!");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error saving file: " + e.getMessage());
        }
    }

    /**
     * Clears the text area and label.
     */
    private void clearData() {
        textArea.setText("");
        lblYearsProcessed.setText("Years Processed: ");
    }

    /**
     * Main method to run the application.
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ProductSalesGUI().setVisible(true));
    }
}
