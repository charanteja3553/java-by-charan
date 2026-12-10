package com.logicalstatements;

import java.util.Scanner;

public class GradeByMarks {

	public static void main(String[] args) {
		System.out.println("Main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Your Marks : ");
		double marks = sc.nextDouble();

		if (marks < 0 || marks > 100) {
			System.out.println("Invalid marks!!");
		} else if (marks >= 90) {
			System.out.println("Grade S");
		} else if (marks >= 80) {
			System.out.println("Grade A");
		} else if (marks >= 70) {
			System.out.println("Grade B");
		} else if (marks >= 60) {
			System.out.println("Grade C");
		} else if (marks >= 45) {
			System.out.println("Grade D");
		} else if (marks >= 35) {
			System.out.println("Just Passed");
		} else {
			System.out.println("Failed");
		}
		System.out.println("Main Method Ended");
		sc.close();
	}

}
