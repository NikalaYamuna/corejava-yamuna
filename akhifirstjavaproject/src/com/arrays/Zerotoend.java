package com.arrays;

import java.util.Arrays;
import java.util.Scanner;

public class Zerotoend {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Array size:");
		int size = sc.nextInt();
		int[] listofnum = new int[size];
		System.out.println("Enter list of numbers:");
		for (int i = 0; i < listofnum.length; i++) {
			listofnum[i] = sc.nextInt();

		}
		int nonzeroindex = 0;

		for (int i = 0; i < listofnum.length; i++) {
			if (listofnum[i] != 0) {
				listofnum[nonzeroindex] = listofnum[i];
				nonzeroindex++;
			}
		}
		while (nonzeroindex < listofnum.length) {
			listofnum[nonzeroindex] = 0;
			nonzeroindex++;
		}
System.out.println("Result: ");
System.out.println(Arrays.toString(listofnum));
sc.close();
	}

}
