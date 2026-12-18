package Collections;

import java.util.ArrayList;
import java.util.List;

public class MaxElement {

	public static void main(String[] args) {
		List<Integer> num=new ArrayList<>();
		int max=0;
		num.add(10);
		num.add(6);
		num.add(3);
		num.add(9);
		num.add(13);
		num.add(17);
		num.add(19);
		num.add(21);
		num.add(26);
		System.out.println("List Of Numbers are : "+num);
		for(int s:num) {
			if(max<s) {
				max=s;
			}
	}
		System.out.println("Max Element:" + max);

}
}