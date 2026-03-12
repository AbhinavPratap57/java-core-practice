package switchSte;

import java.util.Scanner;

public class Food {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your food : ");
		String food = sc.next();
		switch (food) {
		case "samosa", "vodapav" -> System.out.println(food + " price is 200rs .");
		case "panipuri" -> System.out.println(food + " price is 100rs .");
		case "kajukatroi" -> System.out.println(food + " price is 600rs .");
		case "bhelpuri", "bujiya" -> System.out.println(food + " price is 50rs .");
		case "gulabjamun", "rasgula" -> System.out.println(food + " price is 250rs .");
		case "chholasamosa" -> System.out.println(food + " price is 70rs .");
		default -> System.out.println(food + " not Avilable now ..");
		}
	}
}