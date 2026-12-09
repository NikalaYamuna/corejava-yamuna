package Exceptionhandling;

import java.util.Scanner;

class InvalidAmountException extends Exception {
    public InvalidAmountException(String message) {
        super(message);
    }
}

class InvalidPatientIdException extends Exception {
    public InvalidPatientIdException(String message) {
        super(message);
    }
}

class InvalidReasonException extends Exception {
    public InvalidReasonException(String message) {
        super(message);
    }
}

public class CustomException {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.println("--------Hospital Portal---------");

            System.out.println("Enter your Id:");
            String id = sc.nextLine(); 
            if (id == null || id.trim().isEmpty()) {
                throw new InvalidPatientIdException("Invalid Id: ID cannot be empty.");
            }

            System.out.println("Please, tell me the reason for Sickness:");
            String reason = sc.nextLine(); 
            if (reason == null || reason.trim().isEmpty()) {
                throw new InvalidReasonException("Invalid Reason: Reason cannot be empty.");
            }

            System.out.println("Enter Amount to Pay:");
            double amount = sc.nextDouble();
            if (amount <= 0) {
                throw new InvalidAmountException("Invalid Amount: Amount must be greater than zero.");
            }

            System.out.println("Payment Successful! Amount: " + amount);

        } catch (InvalidPatientIdException | InvalidReasonException | InvalidAmountException e) {
            System.out.println("Validation Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Input Error: Please enter valid data types.");
        } finally {
            sc.close();
        }
    }
}
