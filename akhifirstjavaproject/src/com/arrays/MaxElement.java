package com.arrays;

import java.util.Arrays;

public class MaxElement {

	public static void main(String[] args) {
		int[] arr = {19,5,17,18,20,4,22 };
		int first = arr[0];
		for (int i = 1; i < arr.length; i++) {
			boolean found = false;

			for (int j = i + 1; j < arr.length; j++) {
				if (arr[i] < arr[j]) {
					arr[i] = arr[j];
					found = true;
					break;
				}
			}

			if (!found) {
				arr[i] = first;
			}
		}

		System.out.println("Result : "+Arrays.toString(arr));

	}
}
