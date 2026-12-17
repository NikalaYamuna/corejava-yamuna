package com.arrays;

public class SumOfIntegers {

	static int sum = 0;

	static void calculateSum(Object[] obj) {

		for (int i = 0; i < obj.length; i++) {

			if (obj[i] instanceof Integer) {

				sum = sum + (Integer) obj[i];

			} else if (obj[i] instanceof Object[]) {

				calculateSum((Object[]) obj[i]);
			}
		}
	}

	public static void main(String[] args) {

		Object[] obj = { 10, 20, new Object[] { 10, 20, 30 }, new Object[] { 50, 60 } };

		calculateSum(obj);

		System.out.println("Sum of Numbers: " + sum);
	}
}
