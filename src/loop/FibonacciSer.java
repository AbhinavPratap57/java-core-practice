package loop;

import java.util.Scanner;

public class FibonacciSer {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number 1 :- ");
		int n1 = sc.nextInt();
		System.out.println("Enter the number 2:- ");
		int n2 = sc.nextInt();
		System.out.println("Enter the limit of fibo :- ");

		int limit = sc.nextInt();
		System.out.print(n1 + " " + n2 + " ");
//		for (int i = 3; i <= limit; i++) {
//			int n3=n1+n2;
//			
//			System.out.print(n3+" ");
//			n1=n2;
//			n2=n3;
//		}
		int i = 3;
		while (i <= limit) {
			int n3 = n1 + n2;
			System.out.print(n3 + " ");
			n1 = n2;
			n2 = n3;
			i++;
		}
	}

}
