package com.mycompany.productsalesapp;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author zaaki
 */
public class ProductSales implements IProductSales {

    // Sales data for Microphone, Speakers, and Mixing Desk over 2 years
    private final int[][] salesData = {
        {300, 150, 700}, // Year 1
        {250, 200, 600}  // Year 2
    };

    private final int salesLimit = 500;

    @Override
    public int[][] GetProductSales() {
        return salesData;
    }

    @Override
    public int GetTotalSales() {
        int total = 0;
        for (int[] year : salesData) {
            for (int sale : year) {
                total += sale;
            }
        }
        return total;
    }

    @Override
    public double GetAverageSales() {
        int total = GetTotalSales();
        int count = salesData.length * salesData[0].length;
        return (double) total / count;
    }

    @Override
    public int GetSalesOverlimit() {
        int count = 0;
        for (int[] year : salesData) {
            for (int sale : year) {
                if (sale > salesLimit) {
                    count++;
                }
            }
        }
        return count;
    }

    public int GetSalesUnderlimit() {
        int count = 0;
        for (int[] year : salesData) {
            for (int sale : year) {
                if (sale < salesLimit) {
                    count++;
                }
            }
        }
        return count;
    }

    @Override
    public int GetProductsProcessed() {
        return salesData.length; // number of years processed
    }
}
