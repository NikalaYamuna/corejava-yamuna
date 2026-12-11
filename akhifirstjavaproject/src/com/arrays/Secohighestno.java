package com.arrays;

import java.util.Scanner;

public class Secohighestno {

	public static void main(String[] args) {
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter Array size:");
			int size = sc.nextInt();
			int[] listofnum = new int[size];
			System.out.println("Enter list of numbers:");
			for (int i = 0; i < listofnum.length; i++) {
				listofnum[i] = sc.nextInt();

			}
			int max=0;
			int index=0;
			for (int i = 0; i < listofnum.length; i++) {
				if(listofnum[i]>listofnum[index]) {
					max=listofnum[i];
					index++;
				}
			}
			

	}

}
