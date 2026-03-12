package pattern;

import java.util.Scanner;

public class Class2 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number of Rows  :- ");
		int rn = sc.nextInt();
		System.out.println("Enter the number of columns :- ");
		int cn = sc.nextInt();
		System.out.println("---------------1----------------");
		for (int r = 1; r <= rn; r++) {
			for (int c = 1; c <= cn; c++) {
				if (c == 1 || r == rn || r == c) {
					System.out.print("* ");
				} else {
					System.out.print("  ");
				}
			}
			System.out.println();
		}

		System.out.println("-------------2-----------------");
		for (int r = 1; r <= rn; r++) {
			for (int c = 1; c <= cn; c++) {
				if (r == 1 || c == cn || r == c) {
					System.out.print("* ");
				} else {
					System.out.print("  ");
				}
			}
			System.out.println();
		}
		System.out.println("-------------3-----------------");
		for (int r = 1; r <= rn; r++) {
			for (int c = 1; c <= cn; c++) {
				if (r == 1 || c == 1 || r + c == cn + 1) {
					System.out.print("* ");
				} else {
					System.out.print("  ");
				}
			}
			System.out.println();
		}
		System.out.println("-------------4-----------------");
		for (int r = 1; r <= rn; r++) {
			for (int c = 1; c <= cn; c++) {
				if (c == cn || r == rn || r + c == cn + 1) {
					System.out.print("* ");
				} else {
					System.out.print("  ");
				}
			}
			System.out.println();
		}
		System.out.println("-------------5-----------------");
		for (int r = 1; r <= rn; r++) {
			for (int c = 1; c <= cn; c++) {
				if (r == 1 || r == rn || r == c || r + c == cn + 1) {
					System.out.print("* ");
				} else {
					System.out.print("  ");
				}
			}
			System.out.println();
		}
		System.out.println("-------------6-----------------");
		for (int r = 1; r <= rn; r++) {
			for (int c = 1; c <= cn; c++) {
				if (r == c || r + c == cn + 1) {
					System.out.print("* ");
				} else {
					System.out.print("  ");
				}
			}
			System.out.println();
		}
		System.out.println("-------------7-----------------");
		for (int r = 1; r <= rn; r++) {
			for (int c = 1; c <= cn; c++) {
				if (c == 1 || c == cn || r == c || r + c == cn + 1) {
					System.out.print("* ");
				} else {
					System.out.print("  ");
				}
			}
			System.out.println();
		}
		System.out.println("-------------8-----------------");// cn will be odd
		for (int r = 1; r <= rn; r++) {
			for (int c = 1; c <= cn; c++) {
				int m = (cn + 1) / 2;
				if (r == 1 || c == 1 || c == cn || r == rn || c == m) {
					System.out.print("* ");
				} else {
					System.out.print("  ");
				}
			}
			System.out.println();
		}
		System.out.println("-------------9-----------------");
		for (int r = 1; r <= rn; r++) {
			for (int c = 1; c <= cn; c++) {
				if (r == 1 || c == cn || r == c || r + c == cn + 1) {
					System.out.print("* ");
				} else {
					System.out.print("  ");
				}
			}
			System.out.println();
		}
		System.out.println("-------------10(A)-----------------");// cn & rn will be odd.
		for (int r = 1; r <= rn; r++) {
			for (int c = 1; c <= cn; c++) {
				int m = (cn + 1) / 2;
		        int n = (rn + 1) / 2;	
				if (r == 1 || c == 1 || c == cn || r == rn || c == m || r == n) {
					System.out.print("* ");
				} else {
					System.out.print("  ");
				}
			}
			System.out.println();
		}
		System.out.println("-------------10(B)-----------------");// an other ways....... cn & rn will be odd.
		for (int r = 1; r <= rn; r++) {
			for (int c = 1; c <= cn; c++) {
				if (r == 1 || c == 1|| c == cn || r == rn || c == (cn+1)/2 || r == (rn+1)/2) {
					System.out.print("* ");
				} else {
					System.out.print("  ");
				}
			}
			System.out.println();
		}
		System.out.println("-------------11-----------------");
		for (int r = 1; r <= rn; r++) {
			for (int c = 1; c <= cn; c++) {
				int m = (cn + 1) / 2;
              int n = (rn + 1) / 2;	
				if (r == 1 || c == 1 || c == cn || r == rn ||c == m && r == n  ) {
					System.out.print("* ");
				}
				else {
					System.out.print("  ");
				}
			}
			System.out.println();

		}
		System.out.println();System.out.println("-------------11-----------------");
		    for (int r = 1; r <= rn; r++) {
			for (int c = 1; c <= cn; c++) {
				int m = (cn + 1) / 2;
              int n = (rn + 1) / 2;	
				if (r == 1 || c == 1 || c == cn || r == rn  ) {
					System.out.print("* ");
				} else if(c == m && r == n) {
					System.out.print("❤️");
				}
				else {
					System.out.print("  ");
				}
			}
		System.out.println();
	}
	
		
//		System.out.println("-------------12-----------------");
//		for (int r = 1; r <= rn; r++) {
//			for (int c = 1; c <= cn; c++) {
//				if (c == 1 || r == rn || r == c || r + c == cn + 1) {
//					System.out.print("* ");
//				} else {
//					System.out.print("  ");
//				}
//			}
//			System.out.println();
//		}
//		System.out.println("-------------13-----------------");
//		for (int r = 1; r <= rn; r++) {
//			for (int c = 1; c <= cn; c++) {
//				if (c == cn || r == rn || r == c || r + c == cn + 1) {
//					System.out.print("* ");
//				} else {
//					System.out.print("  ");
//				}
//			}
//			System.out.println();
//		}
//		System.out.println("-------------14-----------------");
//		for (int r = 1; r <= rn; r++) {
//			for (int c = 1; c <= cn; c++) {
//				int m = (cn + 1) / 2;
//				if (r == 1 || c == m) {
//					System.out.print("* ");
//				} else {
//					System.out.print("  ");
//				}
//			}
//			System.out.println();
//		}
//		System.out.println("-------------15-----------------");
//		for (int r = 1; r <= rn; r++) {
//			for (int c = 1; c <= cn; c++) {
//				int m = (cn + 1) / 2;
//				if (r == 1 || r == rn || c == m) {
//					System.out.print("* ");
//				} else {
//					System.out.print("  ");
//				}
//			}
//			System.out.println();
//		}
//		System.out.println("-------------16-----------------");
//		for (int r = 1; r <= rn; r++) {
//			for (int c = 1; c <= cn; c++) {
//				int m = (cn + 1) / 2;
//        int n = (rn + 1) / 2;	
//				if (r == 1 || c == 1 || c == cn || r == rn || r == n) {
//					System.out.print("* ");
//				} else {
//					System.out.print("  ");
//				}
//			}
//			System.out.println();
//		}
//		System.out.println("-------------17-----------------");
//		for (int r = 1; r <= rn; r++) {
//			for (int c = 1; c <= cn; c++) {
//				if (r == c || (c + r) == cn + 1) {
//					System.out.print("  ");
//				} else if (r == 1 || c == 1 || c == cn || r == rn || c == r + 1 || c == r - 1 || (c + r) == cn
//						|| (c + r) == cn + 2) {
//
//					System.out.print("* ");
//				} else {
//					System.out.print("  ");
//
//				}
//
//			}
//			System.out.println();
//		}
//
//		System.out.println("-------------18-----------------");// when rows and columes are even.it possible
//		int rn1 = 16, cn1 = 16;
//		for (int r = 1; r <= rn1; r++) {
//			for (int c = 1; c <= cn1; c++) {
//				if (c == 1 || c == cn1 || r == c || r + c == cn1 + 1) {
//					System.out.print("* ");
//				} else {
//					System.out.print("  ");
//				}
//			}
//			System.out.println();
//		}
		
		    
		    
	
	}

}
