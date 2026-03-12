package methods;

import java.util.Scanner;

public class Method2 {
	public static void area(double r) {
		System.out.println("Area()  Start");
		double result=3.14*r*r;
		System.out.println("Area of pizza is = "+result +"sq/ms");
		System.out.println("Area()  End");

	}

	public static void main(String[] args) {
		System.out.println("Main Start");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number :- ");
		double r = sc.nextDouble();
		area (r);
		
		

		System.out.println("Main End");

	}

}
