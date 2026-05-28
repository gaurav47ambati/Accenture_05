package com.tnsif.day1;

public class Operators {

	public static void main(String[] args) {
		int a = 10;
        int b = 5;

        // Arithmetic Operators
        System.out.println("---- Arithmetic Operators ----");
        System.out.println("Addition: " + (a + b));
        System.out.println("Subtraction: " + (a - b));
        System.out.println("Multiplication: " + (a * b));
        System.out.println("Division: " + (a / b));
        System.out.println("Modulus: " + (a % b));

        // Assignment Operators
        System.out.println("\n---- Assignment Operators ----");

        int c = 10;

        c += 5;
        System.out.println("c += 5 : " + c);

        c -= 2;
        System.out.println("c -= 2 : " + c);

        c *= 3;
        System.out.println("c *= 3 : " + c);

        c /= 2;
        System.out.println("c /= 2 : " + c);

        // Comparison Operators
        System.out.println("\n---- Comparison Operators ----");

        System.out.println("a == b : " + (a == b));
        System.out.println("a != b : " + (a != b));
        System.out.println("a > b : " + (a > b));
        System.out.println("a < b : " + (a < b));
        System.out.println("a >= b : " + (a >= b));
        System.out.println("a <= b : " + (a <= b));

        // Logical Operators
        System.out.println("\n---- Logical Operators ----");

        System.out.println("(a > b && b < a) : " + (a > b && b < a));
        System.out.println("(a < b || a > b) : " + (a < b || a > b));
        System.out.println("!(a < b) : " + !(a < b));

        // Bitwise Operators
        System.out.println("\n---- Bitwise Operators ----");

        System.out.println("a & b : " + (a & b));
        System.out.println("a | b : " + (a | b));
        System.out.println("a ^ b : " + (a ^ b));

        // Unary Operators
        System.out.println("\n---- Unary Operators ----");

        int d = 10;

        System.out.println("++d : " + (++d));
        System.out.println("--d : " + (--d));

        // Ternary Operator
        System.out.println("\n---- Ternary Operator ----");

        String result = (a > b) ? "A is Greater" : "B is Greater";

        System.out.println(result);

	}

}
