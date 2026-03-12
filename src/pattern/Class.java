package pattern;

import java.util.Scanner;

public class Class {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number of Rows  :- ");
		int rn = sc.nextInt();
		System.out.println("Enter the number of columns :- ");
		int cn = sc.nextInt();
		for (int r = 1; r <= rn; r++) {
			for (int c = 1; c <= cn; c++) {
				System.out.print(r + " ");
			}
			System.out.println(" ");
		}
		System.out.println("---------------1---------------");
		for (int r = 1; r <= rn; r++) {
			for (int c = 1; c <= cn; c++) {
				System.out.print(c + " ");
			}
			System.out.println(" ");
		}
		System.out.println("--------------2----------------");
		for (int r = rn; r >= 1; r--) {
			for (int c = cn; c >= 1; c--) {
				System.out.print(c + " ");
			}
			System.out.println(" ");
		}
		System.out.println("---------------3---------------");// one way --without if-else statement.
		for (int r = 1; r <= rn; r++) {
			for (int c = 1; c <= cn; c++) {
				System.out.print((r + c) % 2 + " ");
			}
			System.out.println(" ");
		}
		System.out.println("--------------4----------------");// Second way -- if-else statement.
		for (int r = 1; r <= rn; r++) {
			for (int c = 1; c <= cn; c++) {
				if ((r + c) % 2 == 0) {
					System.out.print("1 ");
				} else {
					System.out.print("0 ");
				}
			}
			System.out.println(" ");
		}
		System.out.println("---------------5---------------");
		for (int r = 1; r <= rn; r++) {
			for (int c = 1; c <= cn; c++) {
				if ((r + c) % 2 == 0) {
					System.out.print("🤩 ");// window+.
				} else {
					System.out.print("0 ");
				}
			}
			System.out.println(" ");
		}
		System.out.println("-------------6-----------------");
		for (int r = 1; r <= rn; r++) {
			for (int c = 1; c <= cn; c++) {
				if (r == 1 || c == 1 || c == cn || r == rn) {
					System.out.print("* ");
				} else {
					System.out.print("  ");
				}
			}
			System.out.println();
		}
		System.out.println("------------7------------------");
		for (int r = 1; r <= rn; r++) {
			for (int c = 1; c <= cn; c++) {
				if (r % 2 == 0) {
					System.out.print("1 ");
				} else {
					System.out.print("0 ");
				}
			}
			System.out.println(" ");
		}
		System.out.println("-------------8-----------------");
		for (int r = 1; r <= rn; r++) {
			for (int c = 1; c <= cn; c++) {
				if (c % 2 == 0) {
					System.out.print("1 ");
				} else {
					System.out.print("0 ");
				}
			}
			System.out.println(" ");
		}
		System.out.println("-------------9-----------------");
		for (int r = 1; r <= rn; r++) {
			for (int c = 1; c <= cn; c++) {
				if (r == 1 || c == 1 || c == cn || r == rn ||r==c) {
					System.out.print("* ");
				} else {
					System.out.print("  ");
				}
			}
			System.out.println();
		}
		System.out.println("-------------10-----------------");
		for (int r = 1; r <= rn; r++) {
			for (int c = 1; c <= cn; c++) {
				if (r == 1 || c == 1 || c == cn || r == rn ||(r+c)==rn+1) {
					System.out.print("* ");
				} else {
					System.out.print("  ");
				}
			}
			System.out.println();
		}
		System.out.println("-------------10-----------------");
		for (int r = 1; r <= rn; r++) {
			for (int c = 1; c <= cn; c++) {
				if (r == 1 || c == 1 || c == cn || r == rn ||(r+c==rn+1)|| r==c) {
					System.out.print("  ");
				} else {
					System.out.print("❤️ ");
				}
			}
			System.out.println();
		}
	}
}
