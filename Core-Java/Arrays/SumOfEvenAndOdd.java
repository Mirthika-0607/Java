package com.Arrays;

public class SumOfEvenAndOdd {
	public static void main(String[] args) {
		int[] arr = {1,2,3,4,5,6,7,8,9,10};
		int eSum = 0;
		int oSum = 0;
		for(int i:arr) {
			if(i%2==0)
				eSum += i;
			else
				oSum += i;
		}
		System.out.println(eSum);
		System.out.println(oSum);
	}
}
