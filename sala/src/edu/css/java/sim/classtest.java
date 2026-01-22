package edu.css.java.sim;
import java.util.Scanner;
public class classtest {
	enum Days { SUN, MON, TUE, WED, THU, FRI, SAT };
	public static void main(String args[]){
	Days a;
	// Ask the user for their favorite day
	System.out.println("What's your favorite day? ");
	// Create Scanner object to read input from keyboard
	Scanner keyboard = new Scanner(System.in);
	a = Days.valueOf(keyboard.next());
	// Display the user's favorite day
	System.out.println("Your favorite day is " + a);
	}
	}		