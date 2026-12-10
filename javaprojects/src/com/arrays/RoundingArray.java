package com.arrays;

public class RoundingArray {

	public static void main(String[] args) {
	
		System.out.println("Round Off Number");
		int arr[]={99,95,71,84,81,75,60};
		
		for(int i=0;i<arr.length;i++){
			int remainder =arr[i]%10;
		if(remainder >= 5) {
			arr[i]=arr[i]+(10-remainder);
		}
		else {
			arr[i]=arr[i]-remainder;
		}	
		System.out.println(arr[i]);
		}
	}
	
}
