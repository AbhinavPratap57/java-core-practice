package pattern;

import java.util.Scanner;

public class Pattern1 {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter the number :- ");
	int num=sc.nextInt();
	for(int r=1;r<=num;r++) {
		for(int c=1;c<=num;c++) {
			System.out.print(" *");
//			try {
//				Thread.sleep(500);
//			}catch(InterruptedException e) {
//				return;
//			}
		}
		System.out.println(" ");
	}
//	System.out.println("Enter the number :- ");
//	int num1=sc.nextInt();
//	for(int i=1 ;i<=num1 ;i++) {
//		for(int j=num1;j>=i;j--) {
//			System.out.print("* ");
//		}
//		System.out.println(" ");
//	}
}
}
