package com.java.learning;

public class MortgageTest {

//    public static  double getMortgageCalculator(long principal, float annualInterest, byte loanPeriod) {
//        float monthlyInterest = ((annualInterest/100) / 12);
//        int loanPeriodInMonth = loanPeriod * 12;
//        return (principal * (monthlyInterest * Math.pow(1 + monthlyInterest, loanPeriodInMonth)))/(Math.pow(1 + monthlyInterest, loanPeriodInMonth)-1);
//    }

//    public static double readNumber(String prompt, int min, int max) {
//        Scanner sc = new Scanner(System.in);
//        double number;
//        while(true) {
//        if(!prompt.isEmpty()) {
//            System.out.print(prompt);
//        }
//         number = sc.nextDouble();
//        if(number < min || number > max) {
//            System.out.println("Enter a number between "+ min + " max "+ max);
//            continue;
//        }
//        break;
//        }
//        return  number;
//    }

//    public static double getBalance(long principal, float annualInterest, byte loanPeriod, int numberOfPaymentsMade) {
//        float monthInterest = annualInterest / 100 / 12;
//        int rentalMonth = loanPeriod * 12;
//        return principal * (Math.pow(1 + monthInterest, rentalMonth) - Math.pow(1 + monthInterest, numberOfPaymentsMade)) / (Math.pow(1 + monthInterest, rentalMonth) - 1);
//    }


    public static void  main(String [] args) {
        long principal = (long) Console.readNumber("Principal: ", 100, 1000000000);
        float annualInterest = (float) Console.readNumber("Annual Interest Rate: ", 1, 30);
        byte loanPeriod = (byte) Console.readNumber("Loan Period (Years): ", 1, 30);
        var calculator = new MortgageCalculator(principal, annualInterest, loanPeriod);
        var report = new MortgageReport(calculator);
        report.printMortgage();
        report.printPaymentSchedule();
    }
}
