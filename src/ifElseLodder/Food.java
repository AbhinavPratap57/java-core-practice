package ifElseLodder;

import java.util.Scanner;

public class Food {

	public static void main(String[] args) {
		System.out.println("This code is prefrom by Abhinav Pratap");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your Favourite food :- ");
		String food = sc.next();
		if (food.equals("VodaPav") || food.equals("vodapav")) {
			System.out.println("My Favourite food is :- " + food);
		} else if (food.equals("Samosa") || food.equals("samosa")) {
			System.out.println("My Favourite food is :- " + food);
		} else if (food.equals("BagiyaPava") || food.equals("bagiyapava")) {
			System.out.println("My Favourite food is :- " + food);
		} else if (food.equals("Jalebi") || food.equals("jalebi")) {
			System.out.println("My Favourite food is :- " + food);
		} else if (food.equals("Panipuri") || food.equals("panipuri")) {
			System.out.println("My Favourite food is :- " + food);
		} else {
			System.out.println("This is not my Favourite food is :- " + food);
		}
	}

}
