package com.arrays;

public class KlargestSort {

	public static void main(String[] args) {

		int[] a = { 4, 5, 7, 1, 3 };

		int k = 9;
		
		if (k < 1 || k > a.length) {
            System.out.println("Out of array: k = " + k + " but array has only " + a.length + " elements");
            return;
        }

		for (int x : a) {
			int greater = 0;
			int lower = 0;

			for (int y : a) {
				if (y > x)
					greater++;
				else if (y == x)
					lower++;
			}
			if (greater < k && greater + lower >= k) {
				System.out.println(x);

				break;
			}
		}

	}

}
