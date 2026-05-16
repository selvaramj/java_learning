package com.java.learning;

import java.text.NumberFormat;

public class EmployeeWage {

    public static void main(String[] args) {
        Employee newEmpl = new Employee();
        newEmpl.setBaseSalary(100);
        newEmpl.setHourlyRate(45);
        NumberFormat currency = NumberFormat.getCurrencyInstance();
        System.out.println("Employee salary plus extra worked 20 hours: " + currency.format(newEmpl.calculateWage(20)));
    }
}
