package methods;

import java.util.Scanner;

public class HWMethod1 {
	public static void square(int num) {
		int square = num * num;
		System.out.println("Square of the " + num + " is - " + square);
	}

	public static void cube(int num1) {
		int cube = num1 * num1 * num1;
		System.out.println("Cube of the " + num1 + " is - " + cube);
	}

	public static void average(double match1, double match2, double match3) {
		double average = (match1 + match2 + match3) / 3;
		System.out.println("Average of the 3 matches(" + match1 + "," + match2 + "," + match3
				+ ") of Rohit Sharma is - " + average);
	}

	public static void percentage(double hindi, double english, double science, double maths, double art,
			double socialScience) {
		double percentage = (hindi + english + science + maths + art + socialScience) * 100 / 600;
		System.out.println("Percentage of the student for 6 subjects - " + percentage+" % ");
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("1)Write a java program to find the square using Method.");
		System.out.println("Enter the number of square :- ");
		int num = sc.nextInt();
		square(num);

		System.out.println("2)Write a java program to find the Cube using Method.");
		System.out.println("Enter the number of cube :- ");
		int num1 = sc.nextInt();
		cube(num1);

		System.out.println("3)Write a java program to find Average score of Rohit Sharma in 3 matches.");
		System.out.println("Enter the score  of match 1 :- ");
		double match1 = sc.nextDouble();
		System.out.println("Enter the score  of match 2 :- ");
		double match2 = sc.nextDouble();
		System.out.println("Enter the score  of match 3 :- ");
		double match3 = sc.nextDouble();
		average(match1, match2, match3);

		System.out.println("4)Write a java program to find the parcentage of the student for 6 subjects using Method.");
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
