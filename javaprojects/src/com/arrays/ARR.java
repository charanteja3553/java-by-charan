package com.arrays;

import java.util.Scanner;

public class ARR {

	static boolean isPrime(int n) {

		if (n <= 1)
			return false;

		for (int i = 2; i < n; i++) {
			if (n % i == 0)
				return false;
		}

		return true;
	}

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter array size:");
		int size = sc.nextInt();

		int[] arr = new int[size];

		System.out.println("Enter array elements:");

		for (int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}

		int sum = 0;
		int max = arr[0];
		int min = arr[0];
		int even = 0;
		int odd = 0;

		for (int n : arr) {

			sum = sum + n;

			if (n > max)
				max = n;

			if (n < min)
				min = n;

			if (n % 2 == 0)
				even++;
			else
				odd++;
		}

		System.out.println("Sum: " + sum);
		System.out.println("Average: " + (double) sum / size);
		System.out.println("Maximum: " + max);
		System.out.println("Minimum: " + min);
		System.out.println("Even count: " + even);
		System.out.println("Odd count: " + odd);

		System.out.println("Prime numbers:");

		for (int n : arr) {
			if (isPrime(n))
				System.out.print(n + " ");
		}

		// Bubble Sort

		for (int i = 0; i < arr.length - 1; i++) {

			for (int j = 0; j < arr.length - 1 - i; j++) {

				if (arr[j] > arr[j + 1]) {

					int temp = arr[j];
					arr[j] = arr[j + 1];
					arr[j + 1] = temp;
				}
			}
		}

		System.out.println("\nSorted array:");

		for (int n : arr) {
			System.out.print(n + " ");
		}

		System.out.println("\nReverse array:");

		for (int i = arr.length - 1; i >= 0; i--) {
			System.out.print(arr[i] + " ");
		}

		sc.close();
	}
}