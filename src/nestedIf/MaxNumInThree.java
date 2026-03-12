package nestedIf;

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
		if (a > b) {
			if (a > c) {
				System.out.println(a + "is largest number.");
			} else {
				System.out.println(c + "is largest number.");
			}
		} else {
			if (b > c) {
				System.out.println(b + "is largest number.");
			} else {
			System.out.println(c + "is largest number.");
		}
		}
	}
}
