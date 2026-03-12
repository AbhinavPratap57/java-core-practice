package switchSte;

import java.util.Scanner;

public class AdvSwitch {
//Advance Switch
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your Day : ");
		int day = sc.nextInt();
		switch (day) {
		case 1, 'A' -> System.out.println("Monday");

		case 2, 34, 44 -> System.out.println("Tuesday");

		case 3 -> System.out.println("Wednesday");

		case 4 -> System.out.println("Thursday");

		case 5 -> System.out.println("Friday");

		case 6 -> System.out.println("Saturday");

		case 7 -> System.out.println("Sunday");

		default -> System.out.println("Invalid Input");
		}
	}
}
