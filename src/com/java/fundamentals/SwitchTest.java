package com.java.fundamentals;

import java.util.Scanner;

public class SwitchTest {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("1.Espresso");
        System.out.println("2.Latte");
        System.out.println("3.Cappuccino");
        System.out.println("4.Black Coffee");
        System.out.println("5.Hot Chocolate");
        System.out.println("6.Cold Coffee");
        System.out.println();
        System.out.println("Select your Coffee (1-6) : ");
        byte digit = scanner.nextByte();

        switch (digit){
            case 1:
                System.out.println("Your Espresso is being prepared");
                break;
            case 2:
                System.out.println("Your Latte is being prepared");
                break;
            case 3:
                System.out.println("Your Cappuccino is being prepared");
                break;
            case 4:
                System.out.println("Your Black Coffee is being prepared");
                break;
            case 5:
                System.out.println("Your Hot Chocolate is being prepared");
                break;
            case 6:
                System.out.println("Your Cold Coffee is being prepared");
                break;
            default:
                System.out.println("please select available Coffee!!!");
        }
    }
}
