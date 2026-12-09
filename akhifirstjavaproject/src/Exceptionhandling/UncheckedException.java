package Exceptionhandling;

import java.util.InputMismatchException;
import java.util.Scanner;

public class UncheckedException {
	String n1;

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		UncheckedException u1 = new UncheckedException();
		int[] arr = { 1, 4, 7, 9, 10 };
		try {

			int a = 100;
			int b = 0;

			try {
				System.out.println("Enter a Name:");
				String name = sc.next();
				System.out.println(name.charAt(2));
				try {
					System.out.println("Enter age:");
					int age = sc.nextInt();
				} catch (InputMismatchException e) {
					System.err.println(e.toString());
				}
				System.out.println(name.charAt(7));
			} catch (StringIndexOutOfBoundsException e) {
				System.err.println(e.toString());
			}
			try {
				try {

					u1.n1 = null;
					System.out.println(u1.n1.length());
				} catch (NullPointerException e) {
					System.err.println(e.toString());
				}
				System.out.println(arr[9]);
			} catch (ArrayIndexOutOfBoundsException e) {
				System.err.println(e.toString());
			}
			try {

				UncheckedException parentObj = new UncheckedException();

				Unchecked childObj = (Unchecked) parentObj;

			} catch (ClassCastException e) {
				System.err.println(e.toString());
			}
			int c = a / b;
			System.out.println(c);

		} catch (ArithmeticException e) {
			System.err.println(e.toString());
		}

		finally {
			System.out.println("Finally Executed");
		}
		sc.close();
	}
}

class Unchecked extends UncheckedException {
	public static void main(String[] args) {

	}
}
