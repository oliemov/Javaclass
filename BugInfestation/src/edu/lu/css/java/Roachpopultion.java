package edu.lu.css.java;
import java.util.Scanner;
public class Roachpopultion {
  
  public static final double ONE_BUG_VOLUME = 0.002;
  public static final double GROWTH_RATE = 0.95;

  public static void main(String[] args) {
    Scanner sc = new Scanner (System.in);
    
    double houseVolume;
    int startPopulation;
    int population;
    int countWeeks = 0;
    double totalBugVolume;
    
    System.out.println("Enter the roach house");
    houseVolume = sc.nextDouble();
    
    System.out.println("Starting roach population:");
    startPopulation = sc.nextInt();
    
    population = startPopulation;
    
    totalBugVolume = population * ONE_BUG_VOLUME;
    
    while (totalBugVolume < houseVolume)
    {
    int newBugs = (int)(population * GROWTH_RATE);
    int newBugVolume = (int)(newBugs * ONE_BUG_VOLUME);
    population = (int)(population + newBugs);
    totalBugVolume = (double)(totalBugVolume + newBugVolume);
    countWeeks = countWeeks + 1;
    
        System.out.println("Start Population : " + startPopulation);
        System.out.println("House Volume     : " + houseVolume);
        System.out.println("Weeks            : " + countWeeks);
        System.out.println("Final Population : " + population);
        System.out.println("Bug Volume       : " + totalBugVolume);

        sc.close();
    
    
    
  }
 }
  
}