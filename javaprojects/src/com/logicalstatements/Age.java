package com.logicalstatements;

import java.util.Scanner;

public class Age {

	public static void main(String[] args) {
		System.out.println("Main Method Started");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Your Age : ");
		double age = sc.nextDouble();
		if (age < 0 || age > 100) {
			System.out.println("Invalid Age");
		} else if (age >= 61) {
			System.out.println("OLD Age");
		} else if (age >= 38) {
			System.out.println("Middle Age");
		} else if (age >= 21) {
			System.out.println("Young Age");
		} else if (age >= 14) {
			System.out.println("Teen Age");
		} else {
			System.out.println("Child");
		}
		System.out.println("Main Method Ended");
		sc.close();
	}

}
