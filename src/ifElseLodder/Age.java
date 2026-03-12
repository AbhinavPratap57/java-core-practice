package ifElseLodder;

import java.util.Scanner;

public class Age {

	public static void main(String[] args) {
		System.out.println("This code is prefrom by Abhinav Pratap");

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your Age :- ");
		int age = sc.nextInt();
		if (age > 0 && age <= 5) {
			System.out.println("This " + age + " age is Infant .");
		} else if (age > 0 && age <= 5) {
			System.out.println("This " + age + " age is Child .");
		} else if (age > 5 && age <= 12) {
			System.out.println("This " + age + " age is tenagger .");
		} else if (age > 12 && age <= 50) {
			System.out.println("This " + age + " age is Adult .");
		} else if (age > 50) {
			System.out.println("This " + age + " age is Seniour .");
		} else {
			System.out.println("Invalid Age .");
		}
	}
}
