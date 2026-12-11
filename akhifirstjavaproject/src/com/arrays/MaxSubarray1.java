package com.arrays;

public class MaxSubarray1 {

	public static void main(String[] args) {
		
		        int[] arr = {5, -1, 5, 7, 9, 8};
		        int maxsub = 3;
		        
		        int maxSum = 0; 

		      
		        for (int i = 0; i <= arr.length - maxsub; i++) {
		            int currentSum = 0;

		          
		            for (int j = 0; j < maxsub; j++) {
		                currentSum = currentSum + arr[i + j];
		            }

		           
		            if (currentSum > maxSum) {
		                maxSum = currentSum;
		            }
		        }

		        System.out.println("Maximum Sum: " + maxSum); 
		    }
		}

			

