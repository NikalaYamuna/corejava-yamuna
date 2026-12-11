package com.arrays;

import java.util.Arrays;

public class Roundingofnum {

	public static void main(String[] args) {
	int [] arr= {99,95,71,84,81,75,60};
	for(int i=0;i<arr.length;i++) {
		int r=arr[i]%10;
		if(r<=5) {
		arr[i]=arr[i]-r;
	}
		else {
			int diff=10-r;
			arr[i]=arr[i]+diff;
		}
	}
	System.out.println("The Result is : "+Arrays.toString(arr));
	}}

