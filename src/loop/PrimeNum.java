package loop;

import java.util.Scanner;

public class PrimeNum {
//	public static boolean isPrime(int n) {
//		if (n <= 1) {
//			return false;
//		}
//		for (int i = 2; i < n; i++) {
//			if (n % i == 0) {
//				return false;
//			}
//		}
//		return true;
//	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number :- ");
		int n = sc.nextInt();
		if (isPrime1(n)) {
			System.out.println(n + " is Prime Number.");
		} else if(n%2==0) {
			System.out.println(n+ " is Even number.");
		}
		else {
			System.out.println(n+ " is Odd number.");
		}  

	}
	public static boolean isPrime1(int n) {
		if (n <= 1) {
			return false;
		}
		for (int i = 2; i <=Math.sqrt(n); i++) {
			if (n % i == 0) {
				return false;
			}
		}
		return true;
	}
}
