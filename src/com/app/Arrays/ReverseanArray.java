package com.app.Arrays;

import java.util.Arrays;

public class ReverseanArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] numbers = { 10, 20, 30, 40, 50 };

		int[] result = findReverse(numbers);

		System.out.println(Arrays.toString(result));

	}

	public static int[] findReverse(int[] arr) {

		if (arr == null || arr.length == 0) {
			return new int[0];

		}

		int[] reverse = new int[arr.length];

		for (int i = 0; i < arr.length; i++) {

			reverse[i] = arr[arr.length - 1 - i];
		}

		return reverse;

	}

}
