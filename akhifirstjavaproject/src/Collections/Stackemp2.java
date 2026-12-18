package Collections;

import java.util.Stack;

public class Stackemp2 {

	public static void main(String[] args) {
		Stack<String> data=new Stack<>();
		data.push("JAVA");
		data.push("SQL");
		data.push("HTML");
		System.out.println("Stack Elements are :"+data);
		data.pop();
		System.out.println("After Pop Elements are :"+data);
		
	}

}
