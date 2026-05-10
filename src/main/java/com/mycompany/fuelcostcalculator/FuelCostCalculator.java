/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.fuelcostcalculator;

import java.util.Scanner;
/**
 *
 * @author Ruan
 */
public class FuelCostCalculator {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Enter the total trip distance (km): ");
        double distance = input.nextDouble();
        
        System.out.print("Enter the car's fuel efficiency (km per liter): ");
        double fuelEfficiency = input.nextDouble();
        
        System.out.print("Enter the fuel price per liter: ");
        double fuelPrice = input.nextDouble();
        
        double fuelNeeded = distance / fuelEfficiency;
        
        double totalCost = fuelNeeded * fuelPrice;
        
        System.out.printf("Total fuel cost for the trip: R%.2f%n", totalCost);
        
        input.close();
    }
}
