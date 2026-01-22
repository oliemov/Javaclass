package edu.lu.css.java.pop;
//<-- Missing import
import java.util.Scanner; 

public class Bankbalance {
	public static final double OVERDRAWN_PENALTY = 8.00;
	// 2% annually
	public static final double INTEREST_RATE = 0.02; 

	public static void main(String[] args) {
		double balance;
		System.out.print("Enter your checking account balance: $");
		Scanner keyboard = new Scanner(System.in);
		balance = keyboard.nextDouble();

		System.out.println("Original balance $" + balance);

		if (balance >= 0)
			balance = balance + balance * (INTEREST_RATE / 12);
		else
			balance = balance - OVERDRAWN_PENALTY;

		System.out.print("After adjusting for one month ");
		System.out.println("of interest and penalties,");
		System.out.printf("your new balance is $%.2f%n", balance);
		// good practice to close Scanner
		keyboard.close(); 
	}
}