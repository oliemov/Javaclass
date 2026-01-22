package edu.lu.css.java.kps;
import java.util.Scanner;
public class classkps {
	public static void main (String [] args)
	{
		String s1, s2;
		// Ask the user to enter two lines of text
		System.out.println ("Enter two lines of text:");
		// Create Scanner object for input
		Scanner keyboard = new Scanner (System.in);
		// Read the first line of text
		s1 = keyboard.nextLine ();
		// Read the second line of text
		s2 = keyboard.nextLine ();
		if (s1.equals (s2))
			System.out.println ("The two lines are equal.");
		else
			System.out.println ("The two lines are not equal.");
		if (s2.equals (s1))
			System.out.println ("The two lines are equal.");
		else
			System.out.println ("The two lines are not equal.");
		if (s1.equalsIgnoreCase (s2))
			System.out.println (
					"But the lines are equal, ignoring case.");
		else
			System.out.println (
					"Lines are not equal, even ignoring case.");
	} 
}