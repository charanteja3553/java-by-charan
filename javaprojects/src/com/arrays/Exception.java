package com.arrays;

import java.util.Scanner;

public class Exception {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		int[] arr = { 10, 20, 30, 40, 50 };

		try {

			System.out.println("Enter array index:");
			int index = Integer.parseInt(sc.next());

			System.out.println("Selected element: " + arr[index]);

			System.out.println("Enter divisor:");
			int divisor = Integer.parseInt(sc.next());

			int result = arr[index] / divisor;

			System.out.println("Result: " + result);

			System.out.println("Array elements:");

			for (int n : arr) {
				System.out.println(n);
			}

		} catch (ArithmeticException e) {

			System.out.println("Cannot divide by zero");

		} catch (NumberFormatException e) {

			System.out.println("Enter valid numbers");

		} catch (ArrayIndexOutOfBoundsException e) {

			System.out.println("Invalid array index");

		} finally {

			System.out.println("Execution completed");
			sc.close();
		}

		System.out.println("Program ended");
	}
}