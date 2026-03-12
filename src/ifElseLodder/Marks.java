package ifElseLodder;

import java.util.Scanner;

public class Marks {

	public static void main(String[] args) {
		System.out.println("This code is prefrom by Abhinav Pratap");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your Marks :- ");
		int marks = sc.nextInt();
		if (marks < 100 && marks > 85) {
			System.out.println("Marks of the sudent " + marks + " is Excellent");
		} else if (marks < 85 && marks > 60) {
			System.out.println("Marks of the sudent " + marks + " is Average");
		} else if (marks < 60 && marks > 45) {
			System.out.println("Marks of the sudent " + marks + " is Good");
		} else if (marks < 45 && marks > 35) {
			System.out.println("Marks of the sudent " + marks + " is Poor");
		} else if (marks < 35 && marks > 0) {
			System.out.println("Marks of the sudent " + marks + " is Fail");
		} else {
			System.out.println("Invalid given Marks.");
		}
	}

}
