package com.app.Arrays;

public class FindMaximumandMinimum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		int[] numbers = {45, 10, 85, 25, 5, 60};
		
		
		int[] result = findMaxAndMin(numbers);
		
		System.out.println(result[0]);
		System.out.println(result[1]);

	}
	
	
	public static int[] findMaxAndMin(int[] arr) {
		
		
		
		if(arr ==null || arr.length ==0 ) {
			return new int[] {0,0};
		}
		int max = arr[0];
		int min = arr[0];
		for(int i = 1;i<arr.length;i++) {
			if(max < arr[i]) {
				max = arr[i];
			}else if(min > arr[i]) {
				min = arr[i];
			}
		}
		
		
		return new int[] {min,max};
		
		
	}

}
