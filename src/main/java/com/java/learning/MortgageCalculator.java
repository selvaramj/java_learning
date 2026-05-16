package com.java.learning;

public class MortgageCalculator {
    public static byte PERCENT = 100;
    public static byte MONTH = 12;
    private long principal;
    private double annualInterest;
    private byte loanPeriod;

    MortgageCalculator(long principal, double annualInterest, byte loanPeriod) {
        this.principal = principal;
        this.annualInterest = annualInterest;
        this.loanPeriod = loanPeriod;
    }

    public double calculateMortgage() {
        float monthlyInterest = this.getMonthlyInterest();
        int loanPeriodInMonth = this.getRentalMonth();
        return (this.principal * (monthlyInterest * Math.pow(1 + monthlyInterest, loanPeriodInMonth))) / (Math.pow(1 + monthlyInterest, loanPeriodInMonth) - 1);
    }

    public double getBalance(int numberOfPaymentsMade) {
        float monthInterest = this.getMonthlyInterest();
        int rentalMonth = this.getRentalMonth();
        return this.principal * (Math.pow(1 + monthInterest, rentalMonth) - Math.pow(1 + monthInterest, numberOfPaymentsMade)) / (Math.pow(1 + monthInterest, rentalMonth) - 1);
    }

    public double[] getRemainingBalances() {
        int noOfPaymentsRequired = this.getRentalMonth();
        var balances = new double[noOfPaymentsRequired];

        for (int i = 0; i < noOfPaymentsRequired; i++) {
            balances[i] = this.getBalance(i + 1);
        }
        return balances;
    }

    private int getRentalMonth() {
        return this.loanPeriod * MONTH;
    }

    public byte getLoanPeriod() {
        return this.loanPeriod;
    }

    private float getMonthlyInterest() {
        return ((float) this.annualInterest / PERCENT) / MONTH;
    }
}
