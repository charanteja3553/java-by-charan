package com.arrays;

import java.util.Scanner;

class Student {

    String name;
    int rollNo;
    int[] marks = new int[5];

    Student(String name, int rollNo) {
        this.name = name;
        this.rollNo = rollNo;
    }

    void enterMarks(Scanner sc) {

        System.out.println("Enter 5 subject marks:");

        for (int i = 0; i < marks.length; i++) {
            marks[i] = sc.nextInt();
        }
    }

    int calculateTotal() {

        int total = 0;

        for (int m : marks) {
            total = total + m;
        }

        return total;
    }

    double calculateAverage() {

        return calculateTotal() / 5.0;
    }

    String calculateGrade() {

        for (int m : marks) {
            if (m < 35)
                return "Fail";
        }

        double avg = calculateAverage();

        if (avg >= 90)
            return "A+";
        else if (avg >= 75)
            return "A";
        else if (avg >= 60)
            return "B";
        else if (avg >= 50)
            return "C";
        else
            return "D";
    }

    void display() {

        System.out.println("Name: " + name);
        System.out.println("Roll No: " + rollNo);
        System.out.println("Total: " + calculateTotal());
        System.out.println("Average: " + calculateAverage());
        System.out.println("Grade: " + calculateGrade());
    }
}

public class StudentManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter student name:");
        String name = sc.nextLine();

        System.out.println("Enter roll number:");
        int rollNo = sc.nextInt();

        Student s = new Student(name, rollNo);

        s.enterMarks(sc);

        int choice;

        do {

            System.out.println("\n1. Total Marks");
            System.out.println("2. Average");
            System.out.println("3. Grade");
            System.out.println("4. Student Details");
            System.out.println("5. Update Marks");
            System.out.println("6. Exit");

            System.out.println("Enter choice:");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println(s.calculateTotal());
                    break;

                case 2:
                    System.out.println(s.calculateAverage());
                    break;

                case 3:
                    System.out.println(s.calculateGrade());
                    break;

                case 4:
                    s.display();
                    break;

                case 5:
                    s.enterMarks(sc);
                    break;

                case 6:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 6);

        sc.close();
    }
}