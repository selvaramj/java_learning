package com.java.learning.fundamentals;

/**
 * STEP 1: JAVA FUNDAMENTALS
 *
 * This class demonstrates:
 * 1. Variables and Data Types
 * 2. Operators (arithmetic, logical, comparison)
 * 3. Control Flow (if/else, switch)
 * 4. Loops (for, while, enhanced for)
 *
 * Concepts to understand:
 * - Primitive types: int, double, boolean, char, long, float, byte, short
 * - Reference types: String, objects
 * - Variable scoping
 * - Type casting
 */
public class JavaFundamentals {

    // ============================================
    // 1. VARIABLES AND DATA TYPES
    // ============================================

    public static void demonstrateVariablesAndTypes() {
        System.out.println("\n=== 1. VARIABLES AND DATA TYPES ===");

        // Primitive Types (store actual values)
        int age = 25;                    // Integer (4 bytes, -2^31 to 2^31-1)
        long largeNumber = 9876543210L;  // Long (8 bytes, need 'L' suffix)
        double salary = 50000.50;        // Double (floating point, 8 bytes)
        float height = 5.9f;             // Float (4 bytes, need 'f' suffix)
        boolean isStudent = true;        // Boolean (true/false)
        char grade = 'A';                // Character (single character, uses single quotes)

        // Reference Type (stores reference to object)
        String name = "John Doe";        // String (sequence of characters)

        System.out.println("Age (int): " + age);
        System.out.println("Large Number (long): " + largeNumber);
        System.out.println("Salary (double): " + salary);
        System.out.println("Height (float): " + height);
        System.out.println("Is Student (boolean): " + isStudent);
        System.out.println("Grade (char): " + grade);
        System.out.println("Name (String): " + name);
    }

    // ============================================
    // 2. OPERATORS
    // ============================================

    public static void demonstrateOperators() {
        System.out.println("\n=== 2. OPERATORS ===");

        // Arithmetic Operators
        System.out.println("\n--- Arithmetic Operators ---");
        int a = 10, b = 3;
        System.out.println("Addition: " + a + " + " + b + " = " + (a + b));        // 13
        System.out.println("Subtraction: " + a + " - " + b + " = " + (a - b));     // 7
        System.out.println("Multiplication: " + a + " * " + b + " = " + (a * b));  // 30
        System.out.println("Division: " + a + " / " + b + " = " + (a / b));        // 3 (integer division)
        System.out.println("Modulo (remainder): " + a + " % " + b + " = " + (a % b)); // 1

        // Comparison Operators (return boolean)
        System.out.println("\n--- Comparison Operators ---");
        System.out.println(a + " == " + b + " : " + (a == b));  // false
        System.out.println(a + " != " + b + " : " + (a != b));  // true
        System.out.println(a + " > " + b + " : " + (a > b));    // true
        System.out.println(a + " < " + b + " : " + (a < b));    // false
        System.out.println(a + " >= " + b + " : " + (a >= b));  // true
        System.out.println(a + " <= " + b + " : " + (a <= b));  // false

        // Logical Operators
        System.out.println("\n--- Logical Operators ---");
        boolean x = true, y = false;
        System.out.println(x + " && " + y + " (AND) = " + (x && y));   // false
        System.out.println(x + " || " + y + " (OR) = " + (x || y));    // true
        System.out.println("!" + x + " (NOT) = " + (!x));               // false

        // Assignment Operators
        System.out.println("\n--- Assignment Operators ---");
        int num = 5;
        num += 3;  // num = num + 3
        System.out.println("After += 3: " + num);  // 8
        num -= 2;  // num = num - 2
        System.out.println("After -= 2: " + num);  // 6
        num *= 2;  // num = num * 2
        System.out.println("After *= 2: " + num);  // 12

        // Increment/Decrement
        System.out.println("\n--- Increment/Decrement ---");
        int counter = 5;
        System.out.println("counter: " + counter);
        System.out.println("counter++ (post-increment): " + counter++);  // prints 5, then increments
        System.out.println("counter is now: " + counter);                // 6
        System.out.println("++counter (pre-increment): " + ++counter);   // increments, then prints 7
        counter--;
        System.out.println("After --counter: " + counter);               // 6
    }

    // ============================================
    // 3. CONTROL FLOW: IF/ELSE/SWITCH
    // ============================================

    public static void demonstrateIfElse() {
        System.out.println("\n=== 3. CONTROL FLOW: IF/ELSE/SWITCH ===");

        int score = 85;
        String grade;

        // If/Else If/Else
        System.out.println("\n--- If/Else If/Else ---");
        if (score >= 90) {
            grade = "A";
        } else if (score >= 80) {
            grade = "B";
        } else if (score >= 70) {
            grade = "C";
        } else if (score >= 60) {
            grade = "D";
        } else {
            grade = "F";
        }
        System.out.println("Score: " + score + ", Grade: " + grade);

        // Ternary Operator (shorthand if/else)
        System.out.println("\n--- Ternary Operator ---");
        String status = (score >= 70) ? "PASSED" : "FAILED";
        System.out.println("Status: " + status);

        // Switch Statement
        System.out.println("\n--- Switch Statement ---");
        int day = 3;
        String dayName;

        switch (day) {
            case 1:
                dayName = "Monday";
                break;
            case 2:
                dayName = "Tuesday";
                break;
            case 3:
                dayName = "Wednesday";
                break;
            case 4:
                dayName = "Thursday";
                break;
            case 5:
                dayName = "Friday";
                break;
            case 6:
                dayName = "Saturday";
                break;
            case 7:
                dayName = "Sunday";
                break;
            default:
                dayName = "Invalid day";
        }
        System.out.println("Day " + day + " is: " + dayName);

        // Modern Switch Expression (Java 14+)
        System.out.println("\n--- Modern Switch Expression ---");
        String dayType = switch (day) {
            case 1, 2, 3, 4, 5 -> "Weekday";
            case 6, 7 -> "Weekend";
            default -> "Unknown";
        };
        System.out.println("Day " + day + " is a: " + dayType);
    }

    // ============================================
    // 4. LOOPS: FOR, WHILE, DO-WHILE, ENHANCED FOR
    // ============================================

    public static void demonstrateLoops() {
        System.out.println("\n=== 4. LOOPS ===");

        // Traditional For Loop
        System.out.println("\n--- Traditional For Loop ---");
        System.out.print("Count from 1 to 5: ");
        for (int i = 1; i <= 5; i++) {
            System.out.print(i + " ");
        }
        System.out.println();

        // Nested For Loop
        System.out.println("\n--- Nested For Loop (Multiplication Table) ---");
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                System.out.print(i + "*" + j + "=" + (i * j) + "\t");
            }
            System.out.println();
        }

        // While Loop
        System.out.println("\n--- While Loop ---");
        System.out.print("Count backward from 5: ");
        int count = 5;
        while (count > 0) {
            System.out.print(count + " ");
            count--;
        }
        System.out.println();

        // Do-While Loop (executes at least once)
        System.out.println("\n--- Do-While Loop ---");
        int num = 0;
        System.out.print("Do-while with num=0: ");
        do {
            System.out.print(num + " ");
            num--;
        } while (num > 0);
        System.out.println("(Loop ran once even though condition was false)");

        // Enhanced For Loop (for-each)
        System.out.println("\n--- Enhanced For Loop (for-each) ---");
        int[] numbers = {10, 20, 30, 40, 50};
        System.out.print("Array elements: ");
        for (int n : numbers) {
            System.out.print(n + " ");
        }
        System.out.println();

        // Loop Control: break and continue
        System.out.println("\n--- Break and Continue ---");
        System.out.print("Numbers 1-10 (skip 5): ");
        for (int i = 1; i <= 10; i++) {
            if (i == 5) {
                continue;  // Skip this iteration
            }
            if (i == 8) {
                break;     // Exit loop
            }
            System.out.print(i + " ");
        }
        System.out.println();
    }

    // ============================================
    // 5. ARRAYS
    // ============================================

    public static void demonstrateArrays() {
        System.out.println("\n=== 5. ARRAYS ===");

        // Single-Dimensional Array
        System.out.println("\n--- 1D Array ---");
        int[] scores = {85, 90, 78, 92, 88};
        System.out.println("Scores array: ");
        for (int score : scores) {
            System.out.print(score + " ");
        }
        System.out.println();
        System.out.println("First score: " + scores[0]);
        System.out.println("Array length: " + scores.length);

        // Multi-Dimensional Array (2D)
        System.out.println("\n--- 2D Array ---");
        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        System.out.println("2D Matrix:");
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }

        // Dynamic Array Creation
        System.out.println("\n--- Dynamic Array Creation ---");
        String[] names = new String[3];
        names[0] = "Alice";
        names[1] = "Bob";
        names[2] = "Charlie";
        System.out.println("Names: ");
        for (String name : names) {
            System.out.print(name + " ");
        }
        System.out.println();
    }

    // ============================================
    // 6. TYPE CASTING
    // ============================================

    public static void demonstrateTypeCasting() {
        System.out.println("\n=== 6. TYPE CASTING ===");

        // Widening Casting (automatic, smaller to larger)
        System.out.println("\n--- Widening Casting ---");
        int intValue = 100;
        long longValue = intValue;  // int to long
        double doubleValue = longValue;  // long to double
        System.out.println("int: " + intValue + " -> long: " + longValue + " -> double: " + doubleValue);

        // Narrowing Casting (manual, larger to smaller - risk of data loss)
        System.out.println("\n--- Narrowing Casting ---");
        double myDouble = 9.78;
        int myInt = (int) myDouble;  // double to int (loses decimal)
        System.out.println("double: " + myDouble + " -> int: " + myInt);

        // String to Number
        System.out.println("\n--- String to Number ---");
        String str = "123";
        int strToInt = Integer.parseInt(str);
        System.out.println("String \"" + str + "\" to int: " + strToInt);

        // Number to String
        System.out.println("\n--- Number to String ---");
        int num = 456;
        String numToStr = String.valueOf(num);
        System.out.println("int " + num + " to String: \"" + numToStr + "\"");
    }

    // ============================================
    // MAIN METHOD - Run all demonstrations
    // ============================================

    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║   JAVA FUNDAMENTALS LEARNING GUIDE      ║");
        System.out.println("╚════════════════════════════════════════╝");

        demonstrateVariablesAndTypes();
        demonstrateOperators();
        demonstrateIfElse();
        demonstrateLoops();
        demonstrateArrays();
        demonstrateTypeCasting();

        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║   END OF FUNDAMENTALS DEMONSTRATION      ║");
        System.out.println("╚════════════════════════════════════════╝\n");
    }
}

