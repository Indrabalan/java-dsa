package com.app.Arrays;

import java.util.Arrays;

public class ReverseAnArrayUsingTwoPointers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] numbers = { 10, 20, 30, 40, 50 };

		int[] result = Reverse(numbers);

		System.out.println(Arrays.toString(result));

	}

	public static int[] Reverse(int[] arr) {

		if (arr == null || arr.length == 0) {
			return new int[0];
		}

		int j = 1;
		for (int i = 0; i < arr.length-1; i++) {

			if (arr[i] < arr[j]) {

				int temp = arr[j];

				arr[j] = arr[i];

				arr[i] = temp;
			}
			
			j++;

		}

		return arr;
	}

}
