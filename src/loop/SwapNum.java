package loop;

import java.util.Scanner;

public class SwapNum {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Swappint two number with tempary valriable ");
		System.out.println("Enter the number 1 :- ");
		int n1 = sc.nextInt();
		System.out.println("Enter the number 2:- ");
		int n2 = sc.nextInt();
		int temp=n1;
		n1=n2;
		n2=temp;
		System.out.println("A value is "+n1);
		System.out.println("B value is "+n2);

	}

}
