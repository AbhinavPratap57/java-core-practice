package loop;

import java.util.Scanner;

public class TibonacciSeries {
	public static void main(String[] args) {

	Scanner sc = new Scanner(System.in);
	System.out.println("Enter the number 1 :- ");
	int n1 = sc.nextInt();
	System.out.println("Enter the number 2:- ");
	int n2 = sc.nextInt();
	System.out.println("Enter the number 2:- ");
	int n3 = sc.nextInt();
	System.out.println("Enter the limit of fibo :- ");
	int limit = sc.nextInt();
	System.out.print(n1 + " " + n2 + " "+ n3 + " ");
	for (int i = 3; i <= limit; i++) {
		int n4=n1+n2+n3;
		
		System.out.print(n4+" ");
		n1=n2;
		n2=n3;
		n3=n4;
	}
	}
}

