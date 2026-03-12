package loop;

import java.util.Scanner;

public class WhileLoop {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any number: ");
		int num = sc.nextInt();
		int i = 1;
		while (i <= 10) {
			System.out.println(num + "X" + i + "=" + num * i);
			i++;
		}
		System.out.println("-------------do while loop  --------------");
		int j = 1;
		do {
			System.out.println(num + "X" + j + "=" + num * j);
			j++;

		} while (j <= 10);

//		int num=20;
//	while(num<=40) {
//		System.out.println(num);
//		num++;
//	}
//	
//	System.out.println("-------------while loop  --------------");
//	
//	int num1=0;
//	while(num1>=-10) {
//		System.out.println(num1);
//		num1--;
//	}
//	System.out.println("-------------do while loop  --------------");
//do {
//	System.out.println();
	}
}
