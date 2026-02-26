package com.java.fundamentals;

import java.util.Scanner;

public class IfElseTest {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        //Finding which number is greater from two numbers
        System.out.println("Enter Number1 :");
        int number1 = scanner.nextInt();
        System.out.println("Enter Number2 :");
        int number2 = scanner.nextInt();

        if (number1 > number2) {
            System.out.println(number1 + " is greater");
        } else if (number1 == number2) {
            System.out.println("Both " + number1 + " and " + number2 + " are equal");
        } else {
            System.out.println(number2 + " is greater");
        }

        //Finding which number is greater from three numbers
        System.out.println("Enter Number1 :");
        int num1 = scanner.nextInt();
        System.out.println("Enter Number2 :");
        int num2 = scanner.nextInt();
        System.out.println("Enter Number3 :");
        int num3 = scanner.nextInt();

        if (num1 > num2 && num1 > num3) {
            System.out.println(num1 + " is greater");
        } else if (num2 > num3) {
            System.out.println(num2 + " is greater");
        } else if (num1 == num2 && num1 == num3) {
            System.out.println("Three numbers are equal");
        } else {
            System.out.println(num3 + " is greater");
        }
    }
}