/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.prog_prld_the_q41;

import javax.swing.JOptionPane;

/**
 *
 * @author Contributor
 */
public class Prog_Prld_The_q41 {

    public static void main(String[] args) {
        double gamesPlayed =0;
	double grossSalary = 0;
	double netSalary = 0;

        String input = JOptionPane.showInputDialog("Enter the number of games played");
        gamesPlayed = Integer.parseInt(input);
        grossSalary = calculateGrossSalary(gamesPlayed);
        netSalary = calculateNetSalary(grossSalary);
        System.out.println("The gross salary is R "+ grossSalary);
        System.out.println("The tax amount is R"+ netSalary);
    }
    
    public static double calculateGrossSalary(double gamesP){
        double earnings = 70000;
        double tot =0;
        tot = gamesP*earnings;
        return tot;
    }
    
    public static double calculateNetSalary(double grossS){
        double taxRate =0.25;
        double taxAmount;
        taxAmount = grossS*taxRate;
        return taxAmount;
    }
}
