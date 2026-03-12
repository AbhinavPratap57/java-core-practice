package pattern;

public class Class3 {
	public static void main(String[] args) {
		int rn = 15, cn = 15;
		System.out.println("-------------1A-----------------");
		for (int r = 1; r <= rn; r++) {
			for (int c = 1; c <= cn; c++) {
				int m = (cn + 1) / 2;
				int n = (rn + 1) / 2;
				if (r == 1 || c == 1 || c == cn || r == rn || c == m && r == n) {
					System.out.print("* ");
				} else {
					System.out.print("  ");
				}
			}
			System.out.println();

		}
		System.out.println();
		System.out.println("-------------1B-----------------");
		for (int r = 1; r <= rn; r++) {
			for (int c = 1; c <= cn; c++) {
				int m = (cn + 1) / 2;
				int n = (rn + 1) / 2;
				if (r == 1 || c == 1 || c == cn || r == rn) {
					System.out.print("* ");
				} else if (c == m && r == n) {
					System.out.print("❤️");
				} else {
					System.out.print("  ");
				}
			}
			System.out.println();
		}
		System.out.println("-------------2-----------------");// cn & rn will be odd.
		for (int r = 1; r <= rn; r++) {
			for (int c = 1; c <= cn; c++) {
				int m = (cn + 1) / 2;
				int n = (rn + 1) / 2;
				if (r == 1 || c == 1 || c == cn || r == rn || c == m || r == n) {
					System.out.print("  ");
				} else {
					System.out.print("* ");
				}
			}
			System.out.println();
		}
		System.out.println();
		System.out.println("-------------3-----------------");
		for (int r = 1; r <= rn; r++) {
			for (int c = 1; c <= cn; c++) {
				if (r == 1 || c == 1 || c == cn || r == rn || c == (cn + 1) / 2 || r == (rn + 1) / 2 || r == c) {
					System.out.print("* ");
				} else if (c == (cn + 1) / 2 && r == (rn + 1) / 2) {
					System.out.print("❤️");
				} else {
					System.out.print("  ");
				}
			}
			System.out.println();
		}
		System.out.println("-------------4-----------------");
		for (int r = 1; r <= rn; r++) {
			for (int c = 1; c <= cn; c++) {
				if (c == (cn + 1) / 2 && r == (rn + 1) / 2) {
					System.out.print("❤️");
				} else if (r == 1 || c == 1 || c == cn || r == rn || r == c || r + c == cn + 1) {
					System.out.print("  ");
				} else {
					System.out.print("# ");
				}
			}
			System.out.println();
		}
		System.out.println();
		System.out.println("-------------5-----------------");

		for (int r = 1; r <= rn; r++) {
			for (int c = 1; c <= cn; c++) {
				if (c == (cn + 1) / 2 && r == (rn + 1) / 2) {
					System.out.print("❤️");
				} else if (r == 1 || c == 1 || c == cn || r == rn || r == c || r + c == cn + 1 || c == (cn + 1) / 2
						|| r == (rn + 1) / 2) {
					System.out.print("  ");
				} else {
					System.out.print("# ");
				}
			}
			System.out.println();
		}
		System.out.println("-------------6-----------------");

		for (int r = 1; r <= rn; r++) {
			for (int c = 1; c <= cn; c++) {
				if (r == 1 || c == 1 || c == cn || r == rn || r == c || r + c == cn + 1 || c == (cn + 1) / 2
						|| r == (rn + 1) / 2) {
					System.out.print("* ");
				} else {
					System.out.print("  ");
				}
			}
			System.out.println();
		}
		System.out.println("-------------7----------------");

		for (int r = 1; r <= rn; r++) {
			for (int c = 1; c <= cn; c++) {
				if (r == c || r + c == cn + 1 || c == (cn + 1) / 2 || r == (rn + 1) / 2) {
					System.out.print("* ");
				} else {
					System.out.print("  ");
				}
			}
			System.out.println();
		}

		System.out.println("-------------8----------------");

		for (int r = 1; r <= rn; r++) {
			for (int c = 1; c <= cn; c++) {
				if (r == 1 && c < (cn + 1) / 2 || c == 1 || c == cn && r > (rn / 2) + 1 || r == rn || c == (cn + 1) / 2
						|| r == (rn + 1) / 2) {
					System.out.print("* ");
				} else {
					System.out.print("  ");
				}
			}
			System.out.println();
		}
		System.out.println("-------------9----------------");

		for (int r = 1; r <= rn; r++) {
			for (int c = 1; c <= cn; c++) {
				if (r == 1 && c > (cn + 1) / 2 || c == 1 && r > (rn / 2) + 1 || c == cn || r == rn || c == (cn + 1) / 2
						|| r == (rn + 1) / 2) {
					System.out.print("* ");
				} else {
					System.out.print("  ");
				}
			}
			System.out.println();
		}
		System.out.println("-------------10----------------");

		for (int r = 1; r <= rn; r++) {
			for (int c = 1; c <= cn; c++) {
				if (r == 1 || c == 1 && r < (rn / 2) + 1 || c == cn || r == rn && c > (cn + 1) / 2 || c == (cn + 1) / 2

						|| r == (rn + 1) / 2) {
					System.out.print("* ");
				} else {
					System.out.print("  ");
				}
			}
			System.out.println();
		}
		System.out.println("-------------11----------------");

		for (int r = 1; r <= rn; r++) {
			for (int c = 1; c <= cn; c++) {
				if (r == 1 || c == 1 || c == cn && r < (rn / 2) + 1 || r == rn && c < (cn + 1) / 2 || c == (cn + 1) / 2

						|| r == (rn + 1) / 2) {
					System.out.print("* ");
				} else {
					System.out.print("  ");
				}
			}
			System.out.println();
		}
		System.out.println("-------------12----------------");

		for (int r = 1; r <= rn; r++) {
			for (int c = 1; c <= cn; c++) {
				if (r == 1 && c < (cn + 1) / 2 || c == 1 && r < (rn / 2) + 1 || c == cn && r > (rn / 2) + 1
						|| r == rn && c > (cn + 1) / 2 || c == (cn + 1) / 2

						|| r == (rn + 1) / 2) {
					System.out.print("* ");
				} else {
					System.out.print("  ");
				}
			}
			System.out.println();
		}
		System.out.println("-------------13----------------");

		for (int r = 1; r <= rn; r++) {
			for (int c = 1; c <= cn; c++) {
				if (r == 1 && c > (cn + 1) / 2 || c == 1 && r > (rn / 2) + 1 || c == cn && r < (rn / 2) + 1
						|| r == rn && c < (cn + 1) / 2 || c == (cn + 1) / 2

						|| r == (rn + 1) / 2) {
					System.out.print("* ");
				} else {
					System.out.print("  ");
				}
			}
			System.out.println();
		}
		System.out.println("-------------14----------------");

		for (int r = 1; r <= rn; r++) {
			for (int c = 1; c <= cn; c++) {
				if (r == 1 && c > (cn + 1) / 2 || c == 1 && r > (rn / 2) + 1 || c == cn && r < (rn / 2) + 1
						|| r == rn && c < (cn + 1) / 2 || c == (cn + 1) / 2 || r == c || r == (rn + 1) / 2) {
					System.out.print("* ");
				} else {
					System.out.print("  ");
				}
			}
			System.out.println();
		}
		System.out.println("-------------15----------------");

		for (int r = 1; r <= rn; r++) {
			for (int c = 1; c <= cn; c++) {
				if (r == 1 && c < (cn + 1) / 2 || c == 1 && r > (rn / 2) + 1 || c == cn && r < (rn / 2) + 1
						|| r == rn && c > (cn + 1) / 2 || c == (cn + 1) / 2

						|| r == (rn + 1) / 2) {
					System.out.print("* ");
				} else {
					System.out.print("  ");
				}
			}
			System.out.println();
		}
		System.out.println("-------------15----------------");

		for (int r = 1; r <= rn; r++) {
			for (int c = 1; c <= cn; c++) {
				if (r == 1 && c < (cn + 1) / 2 || c == 1 && r > (rn / 2) + 1 || c == cn && r < (rn / 2) + 1
						|| r == rn && c > (cn + 1) / 2 || c == (cn + 1) / 2 || r == c || r + c == rn + 1
						|| r == (rn + 1) / 2) {
					System.out.print("* ");
				} else {
					System.out.print("  ");
				}
			}
			System.out.println();
		}
		System.out.println("-------------16----------------");

		for (int r = 1; r <= rn; r++) {
			for (int c = 1; c <= cn; c++) {
				if (r == 1 && c > (cn + 1) / 2 || c == 1 && r < (rn / 2) + 1 || c == cn && r > (rn / 2) + 1
						|| r == rn && c < (cn + 1) / 2 || c == (cn + 1) / 2

						|| r == (rn + 1) / 2) {
					System.out.print("* ");
				} else {
					System.out.print("  ");
				}
			}
			System.out.println();
		}
		System.out.println("-------------16----------------");

		for (int r = 1; r <= rn; r++) {
			for (int c = 1; c <= cn; c++) {
				if (r == 1 && c > (cn + 1) / 2 || c == 1 && r < (rn / 2) + 1 || c == cn && r > (rn / 2) + 1
						|| r == rn && c < (cn + 1) / 2 || c == (cn + 1) / 2 || r == c || r + c == rn + 1
						|| r == (rn + 1) / 2) {
					System.out.print("* ");
				} else {
					System.out.print("  ");
				}
			}
			System.out.println();
		}
		System.out.println("-------------17----------------");

		for (int r = 1; r <= rn; r++) {
			for (int c = 1; c <= cn; c++) {
				if (r == 1 && c < (cn + 1) / 2 || c == 1 || c == cn && r > (rn / 2 + 1) || r == (rn + 1) / 2
						|| c == (cn + 1) / 2 || r == (rn + 1) / 2) {
					System.out.print("  ");
				} else {
					System.out.print("* ");
				}
			}
			System.out.println();
		}
		System.out.println("-------------18----------------");

		for (int r = 1; r <= rn; r++) {
			for (int c = 1; c <= cn; c++) {
				if (r == 1 && c < (cn + 1) / 2 || c == 1 && r < (rn / 2 + 1) || c == cn && r > (rn / 2 + 1)
						|| r == rn && c > (rn + 1) / 2 || c == (cn + 1) / 2 || r == (rn + 1) / 2) {
					System.out.print("  ");
				} else {
					System.out.print("* ");
				}
			}
			System.out.println();
		}
	}
}
