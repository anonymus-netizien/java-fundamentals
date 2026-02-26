package com.java.fundamentals;

import java.util.Scanner;

public class StudentGrade {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter Subject1 Marks :");
        byte subject1Marks = scanner.nextByte();
        System.out.println("Enter Subject2 Marks :");
        byte subject2Marks = scanner.nextByte();
        System.out.println("Enter Subject3 Marks :");
        byte subject3Marks = scanner.nextByte();
        System.out.println("Enter Subject4 Marks :");
        byte subject4Marks = scanner.nextByte();
        System.out.println("Enter Subject5 Marks :");
        byte subject5Marks = scanner.nextByte();

        int averageMarks = (subject1Marks + subject2Marks + subject3Marks + subject4Marks + subject5Marks) / 5;
        System.out.println("Subject1 Marks : " + subject1Marks);
        System.out.println("Subject1 Marks : " + subject2Marks);
        System.out.println("Subject1 Marks : " + subject3Marks);
        System.out.println("Subject1 Marks : " + subject4Marks);
        System.out.println("Subject1 Marks : " + subject5Marks);
        System.out.println();
        System.out.println("Average Marks : " + averageMarks);

        if (averageMarks > 80)
            System.out.println("Student Grade is A");
        else if (averageMarks >= 70) {
            System.out.println("Student Grade is B");
        }else if (averageMarks >= 60) {
            System.out.println("Student Grade is C");
        }else if (averageMarks >= 50) {
            System.out.println("Student Grade is D");
        }else if (averageMarks >= 40) {
            System.out.println("Student Grade is E");
        }else if (averageMarks >= 35) {
            System.out.println("Student Grade is F");
        }else
            System.out.println("Student is Failed");
    }
}