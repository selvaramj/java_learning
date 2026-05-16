package com.java.learning;

public class Employee {
    private int basicSalary;
    private int hourlyRate;

    public void setBaseSalary(int salary) {
        if(salary <=0 ) {
            throw new IllegalArgumentException("Salary must be greater than zero.");
        }
        this.basicSalary = salary;
    }

    public int getBaseSalary() {
        return this.basicSalary;
    }

    public void setHourlyRate(int rate) {
        if(rate <=0 ) {
            throw new IllegalArgumentException("Rate must be greater than zero.");
        }
        this.hourlyRate = rate;
    }

    public int getHourlyRate() {
        return this.hourlyRate;
    }

    public int calculateWage(int hoursWorked) {
        return basicSalary + (hourlyRate * hoursWorked);
    }

}
