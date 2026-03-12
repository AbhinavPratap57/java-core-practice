package ifElseLodder;

import java.util.Scanner;

public class MaxNumInThree {

	public static void main(String[] args) {
		System.out.println("This code is prefrom by Abhinav Pratap");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter first number :- ");
		int a = sc.nextInt();
		System.out.println("Enter second number :- ");
		int b = sc.nextInt();
		System.out.println("Enter third number :- ");
		int c = sc.nextInt();
		if (a > b && a > c) {
			System.out.println(a + "is  maximum.");
		} else if (b > a && b > c) {
			System.out.println(b + " is maximum.");
		} 
		else {

			System.out.println( c + " is maximum.");
		}
	}

}
