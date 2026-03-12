package loop;

import java.util.Scanner;

public class HW2Scanner {

	public static void main(String[] args) {
		System.out.println(" Using Scanner object prefrom program.");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your name :- ");
		String s = sc.nextLine();
		System.out.println("Enter your email :- ");
		String e = sc.nextLine();
		System.out.println("Enter your gender :- ");
		char gen = sc.next().charAt(0);
		System.out.println("Enter your age :- ");
		int age = sc.nextInt();
		System.out.println("Enter your parcentage :- ");
		float parcentage = sc.nextFloat();
		System.out.println("Enter your phone no :- ");
		Long phoneNo = sc.nextLong();
		System.out.println("Enter your bankBalance :- ");
		Double bankBalance = sc.nextDouble();

		System.out.println("----------------To print the result---------------------");
		System.out.println("My name is  :- " + s);
		System.out.println("My email is  :- " + e);
		System.out.println("My  gender is :- " + gen);
		System.out.println("My  age  is :- " + age);
		System.out.println("My  parcentage is   :- " + parcentage);
		System.out.println("My  Pnone number  is :- " + phoneNo);
		System.out.println("My bankBalance  is  :- " + bankBalance);

	}

}
