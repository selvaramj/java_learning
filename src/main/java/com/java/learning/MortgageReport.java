package com.java.learning;

import java.text.NumberFormat;

public class MortgageReport {
    private MortgageCalculator mortgageCalculator;

    MortgageReport(MortgageCalculator mortgageCalculator) {
        this.mortgageCalculator = mortgageCalculator;
    }

    public void printMortgage() {
        double mortgageAmount = this.mortgageCalculator.calculateMortgage();
        String mortgageFormatted = NumberFormat.getCurrencyInstance().format(mortgageAmount);
        System.out.println();
        System.out.println("MORTGAGE: " + mortgageFormatted);
    }

    public void printPaymentSchedule() {
        System.out.println();
        System.out.println("PAYMENT SCHEDULE");
        System.out.println("----------------");
        byte index = 0;
        for (double balance : mortgageCalculator.getRemainingBalances()) {
            System.out.println("After " + ++index + " month payment, the balance is " + NumberFormat.getCurrencyInstance().format(balance));
        }
    }

}
