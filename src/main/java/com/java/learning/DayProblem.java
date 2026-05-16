package com.java.learning;

import java.text.NumberFormat;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class DayProblem {

    static final Map<Integer, String> DAY = new HashMap<>();

    static  {
            DAY.put(1, "Sunday");
            DAY.put(2, "Monday");
            DAY.put(3, "Tuesday");
            DAY.put(4, "Wednesday");
            DAY.put(5, "Thrusday");
            DAY.put(6, "Friday");
            DAY.put(7, "Saturday");
    }



    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    byte b = 12;
    short s = 12345;
    int i = 123456789;
    long l = 12345678123L;
    float f = 3.12F;
    double dd = 1234567890.34567890D;
    dd = l;
        NumberFormat format = NumberFormat.getCurrencyInstance();
        format.format(1234567.8765);
        System.out.println(format.format(1234567.8765));
    System.out.print("Enter a day: ");
    int n = sc.nextInt();
    System.out.print("Enter a day which you would like to find before on previous date: ");
    int d = sc.nextInt();
    final byte NO_OF_DAYS_PER_WEEK = 7;
    int noOfDaysBeforeForgivenInput = (n+1) - (d%NO_OF_DAYS_PER_WEEK);
    System.out.println(DAY.get((noOfDaysBeforeForgivenInput + NO_OF_DAYS_PER_WEEK)%7) + " " + ((noOfDaysBeforeForgivenInput + NO_OF_DAYS_PER_WEEK))%7);
    }
}
