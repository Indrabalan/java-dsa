package com.app.Arrays;

import java.util.Arrays;

public class EvenNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] numbers = { 10, 15, 20, 25, 30, 35, 40 };

		  int [] even = findEven(numbers);
		  System.out.println(Arrays.toString(even));

	}

	static int[] findEven(int[] numbers) {

		int count = 0;
		for (int i = 0; i < numbers.length; i++) {
			if (numbers[i] % 2 == 0) {
				count++;
			}
		}

	    int[] even = new int[count];
	    int k = 0;
	    for(int j=0;j<numbers.length;j++) {
	    	if(numbers[j]%2==0) {
	    		even[k++] = numbers[j];
	    	}
	    }

		return even;
	}

}
