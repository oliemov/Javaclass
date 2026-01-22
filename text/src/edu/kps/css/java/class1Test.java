package edu.kps.css.java;

import java.util.Scanner;

public class Test {
	enum Days { SUN, MON, TUE, WED, THU, FRI, SAT }

	public static void main(String[] args) {
		Days a;
		System.out.println("What's your favorite day? ");
		Scanner keyboard = new Scanner(System.in);

		try {
			a = Days.valueOf(keyboard.next().toUpperCase());
			System.out.println("Your favorite day is " + a);
		} catch (IllegalArgumentException e) {
			System.out.println("Invalid input. Please enter SUN, MON, TUE, WED, THU, FRI, or SAT.");
		}

		keyboard.close();
	}
}