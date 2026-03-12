package switchSte;

import java.util.Scanner;

public class MonthSwitch {
	// Advance Switch
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your Month : ");
		int month = sc.nextInt();
		switch (month) {
		case 1 -> System.out.println(month+".January");
		case 2 -> System.out.println(month+".February");
		case 3 -> System.out.println(month+".March");
		case 4 -> System.out.println(month+".April");
		case 5 -> System.out.println(month+".May");
		case 6 -> System.out.println(month+".June");
		case 7 -> System.out.println(month+".July");
		case 8 -> System.out.println(month+".August");
		case 9 -> System.out.println(month+".September");
		case 10 -> System.out.println(month+".October");
		case 11 -> System.out.println(month+".November");
		case 12 -> System.out.println(month+".December");
		default -> System.out.println(month + " Invalid Month");
		}
	}
}
