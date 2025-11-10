/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

package com.mycompany.productsales;

import com.mycompany.productsalesapp.ProductSales;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the ProductSales class.
 * 
 * Author: Zaaki
 */
public class ProductSalesTest {
    
    /**
     * Test to determine that the correct number of sales
     * over the limit (500) are returned.
     */
    @Test
    public void GetSalesOverLimit_ReturnsNumberOfSales() {
        // Arrange
        ProductSales ps = new ProductSales();

        // Act
        int actual = ps.GetSalesOverlimit(); 
        int expected = 2; // (700 and 600 are over 500)

        // Assert
        assertEquals(expected, actual, "Expected 2 sales to be over the limit of 500");
    }
    
    /**
     * Test to determine that the correct number of sales
     * under the limit (500) are returned.
     */
    @Test
    public void GetSalesUnderLimit_ReturnsNumberOfSales() {
        // Arrange
        ProductSales ps = new ProductSales();

        // Act
        int actual = ps.GetSalesUnderlimit(); 
        int expected = 4; // (300, 150, 250, 200 are under 500)

        // Assert
        assertEquals(expected, actual, "Expected 4 sales to be under the limit of 500");
    }
}
