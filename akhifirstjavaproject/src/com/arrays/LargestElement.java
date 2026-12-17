package com.arrays;

import java.util.Arrays;
import java.util.Scanner;

public class LargestElement {
	static int max = 0;

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter size:");
		int size = sc.nextInt();

		int[] listnum = new int[size];
		System.out.println("Enter List of numbers:");
		for (int i = 0; i < listnum.length; i++) {
			listnum[i] = sc.nextInt();
			if (listnum[i] > max) {
				max = listnum[i];
			}
		}
		System.out.println(Arrays.toString(listnum));
		System.out.println("Max Element:" + max);
		sc.close();
	}

}
