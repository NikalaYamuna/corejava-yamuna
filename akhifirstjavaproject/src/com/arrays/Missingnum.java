package com.arrays;

import java.util.ArrayList;
import java.util.List;

public class Missingnum {

	public static void main(String[] args) {
		
	List<Integer> num=new ArrayList<>();
	
	num.add(1);
	num.add(3);
	num.add(5);
	num.add(9);
	System.out.println("List of numbers:"+num);
	  List<Integer> missList = new ArrayList<>();

     
      int expected = num.get(0);

      for (int current : num) {
          while (expected < current) {
              missList.add(expected);
              expected++;
          }
         
          expected = current + 1;
      }
//	for(int i=num.get(0);i<=num.get(num.size()-1);i++) {
//		if(!num.contains(i)) {
//			System.out.println("Missing number:"+i);
//		}
//	}
	
      System.out.println("Missing number:"+missList);

}
}