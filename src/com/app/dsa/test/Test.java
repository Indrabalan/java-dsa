package com.app.dsa.test;

import java.util.Arrays;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] num = { 10, 20, 30, 40, 50 };

		for (int i = 0; i < num.length; i++) {
			if (num[i] == 30) {
				System.out.println(i + " : " + num[i]);
				break;
			}
		}

		int[] numbers11= { 10, 20, 30, 40, 50 };

		int sum = 0;

		for (int i = 0; i < numbers11.length; i++) {

			sum += numbers11[i];
		}

		System.out.println(sum);

		int sum1 = Arrays.stream(numbers11).sum();

		System.out.println(sum1);

//	Find duplicate numbers
//
		int[] numbers1 = { 10, 20, 30, 20, 40 };

		for (int i = 0; i < numbers1.length; i++) {

			for (int j = i + 1; j < numbers1.length; j++) {
				if (numbers1[i] == numbers1[j]) {
                        System.out.println(numbers1[i]);
				}
			}
		}
		
		
		


	}
	
	

}
