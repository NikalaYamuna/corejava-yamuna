package Exceptionhandling;

import java.util.Scanner;

class InvalidAgeForRegistrationException extends Exception {
	public InvalidAgeForRegistrationException(String message) {
		super(message);
	}
}

class InvalidLicenseNumberException extends Exception {
	public InvalidLicenseNumberException(String message) {
		super(message);
	}
}

class DrivingTestNotQualifiedException extends Exception {
	public DrivingTestNotQualifiedException(String message) {
		super(message);
	}
}

class InsufficientAmountException extends Exception {
	public InsufficientAmountException(String message) {
		super(message);
	}
}

public class VehicleRegistration {

	public static void main(String[] args) throws Exception {
		Scanner sc=new Scanner(System.in);
		
			System.out.println("------------Vehicle-Registration---------------- ");
			try {
			System.out.println("Enter your age:");
			String age=sc.nextLine();
			
			
			if(age =="") {
				throw new InvalidAgeForRegistrationException("");
			}
			
			int num=Integer.parseInt(age);
			if(num <18) {
				throw new InvalidAgeForRegistrationException("Invalid Age");
			}
			else {
			
			System.out.println("Enter your License Number:");
			String lic=sc.nextLine();
			if(lic.trim().isEmpty() || lic.trim().length() != 8) {
				throw new InvalidLicenseNumberException("Invalid License");
			}
			
			else {
			System.out.println("Are you Qualified Test or not?");
			boolean test=sc.nextBoolean();
			if(!test) {
				throw new DrivingTestNotQualifiedException("You are not Eligible for Vehicle Registartion");
			}
			else {
				System.out.println("Enter Amount : ");
				double amount=sc.nextDouble();
				if(amount<1500) {
					throw new InsufficientAmountException("Insufficient amount");
				}
			}
			}}}
			catch(InvalidAgeForRegistrationException|InvalidLicenseNumberException | DrivingTestNotQualifiedException|InsufficientAmountException e ) {
				System.err.println("Input Error: Please, Make sure All the Details are Valid."+e.toString());
			}
			catch (Exception e) {
	            System.out.println("Input Error: Please, Make sure All the Details are Valid.");
			}
			finally {
				
				System.out.println("------------Thanks for Visiting----------------!!");
				sc.close();
			}
	
	}
}
