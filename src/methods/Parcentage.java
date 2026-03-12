package methods;

import java.util.Scanner;

public class Parcentage {
	public static void percentage(double hindi, double english, double science, double maths, double art,
			double socialScience) {
		double percentage = (hindi + english + science + maths + art + socialScience) * 100 / 600;
		System.out.println("Percentage of the student for 6 subjects - " + percentage + " % ");
		if (percentage > 0 && percentage <= 35) {
			System.out.println(percentage + " % " + " is student Failed percentage. ");
		} else if (percentage > 35 && percentage <= 55) {
			System.out.println(percentage + " % " + " is student Good percentage. ");
		} else if (percentage > 55 && percentage <= 75) {
			System.out.println(percentage + " % " + " is student Average percentage. ");
		} else if (percentage > 75 && percentage <= 100) {
			System.out.println(percentage + " % " + " is student Excellent percentage. ");
		} else {
			System.out.println(percentage + " % " + " is Invalid percentage. ");
		}
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Write a java program to find the parcentage of the student for 6 subjects using Method.");
		System.out.println("Enter the marks of Hindi :- ");
		double hindi = sc.nextDouble();
		System.out.println("Enter the marks of English :- ");
		double english = sc.nextDouble();
		System.out.println("Enter the marks of science :- ");
		double science = sc.nextDouble();
		System.out.println("Enter the marks of maths  :- ");
		double maths = sc.nextDouble();
		System.out.println("Enter the marks of art :- ");
		double art = sc.nextDouble();
		System.out.println("Enter the marks of socialScience :- ");
		double socialScience = sc.nextDouble();
		percentage(hindi, english, science, maths, art, socialScience);
	}

}
