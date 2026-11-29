package com.app.Arrays;

public class SumAndAverage {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] numbers = { 10, 25, 30, 40, 50 };
		
		double[] result = findSumAndAverage(numbers);
		
		System.out.println("Sum : "+result[0]);
		System.out.println("Average : "+result[1]);

	}

	static double[] findSumAndAverage(int[] arr) {

		if (arr == null || arr.length == 0) {
			return new double[] { 0, 0 };
		}

		long sum = 0;

		for (int i = 0; i < arr.length; i++) {
			sum += arr[i];
		}
        
		double avg = (double)sum / arr.length;
		return new double[] { sum, avg };
	}

}
