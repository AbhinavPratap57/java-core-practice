package pattern;

public class Class5 {
	public static void main(String[] args) {

		int num = 13;
	System.out.println(" --------------------------------------- ");
	for (int r = 1; r <= num; r++) {
		for (int s = 1; s <= (num - r); s++) {
			System.out.print("  ");
		}
		for (int c = 1; c <= 2 * r - 1; c++) {
			System.out.print("* ");
		}
		System.out.println();
	}
	for (int r = num-1; r >= 1; r--) // outer loop ----reverse
	{
		for (int s = 1; s <= (num - r); s++) {
			System.out.print("  ");
		}
		for (int c = 1; c <= 2 * r - 1; c++) {
			System.out.print("* ");
		}
		System.out.println();
	}
		System.out.println(" -------------------holo pyramid-------------------- ");
		for (int r = num ; r >= 2; r--) // outer loop ----reverse
		{
			for (int s = 1; s <= (num - r); s++) {
				System.out.print("  ");
			}
			for (int c = 1; c <= 2 * r - 1; c++) {
				if (c == 1 || c == (2 * r) - 1 || r == num) {
					System.out.print("0 ");
				} else if (r == 4||r==2||r==3||r==5||r==6||r==7 ) {
					System.out.print("* ");

				} else {
					System.out.print("  ");

				}
			}
			System.out.println();
		}
		for (int r = 1; r <= num; r++) {
			for (int s = 1; s <= (num - r); s++) {
				System.out.print("  ");
			}
			for (int c = 1; c <= 2 * r - 1; c++) {
				if (c == 1 || c == (2 * r) - 1 || r == num) {
					System.out.print("0 ");
				} else if (r == c || r == num - 1 || r == num - 3 || r == num - 2 || c == num) {
					System.out.print("* ");

				} else {
					System.out.print("  ");

				}
			}
			System.out.println();
		}
		System.out.println(" --------------Dimond------------------------- ");
		for (int r = num / 2 + 4; r <= num; r++) {
			for (int s = 1; s <= (num - r); s++) {
				System.out.print("  ");
			}
			for (int c = 1; c <= 2 * r - 1; c++) {
				if (r == num / 2 + 4 || c == 1 || c == 2 * r - 1) {
					System.out.print("* ");
				} else {
					System.out.print("  ");
				}
			}
			System.out.println();
		}
		for (int r = num - 1; r >= 1; r--) // outer loop ----reverse
		{
			for (int s = 1; s <= (num - r); s++) {
				System.out.print("  ");
			}
			for (int c = 1; c <= 2 * r - 1; c++) {
				if (c == 1 || c == 2 * r - 1) {
					System.out.print("* ");
				} else {
					System.out.print("  ");
				}
			}
			System.out.println();
		}
		System.out.println(" --------------------------------------- ");
		for (int r = 1; r <= num; r++) {
			for (int s = 1; s <= (num - r); s++) {
				System.out.print("  ");
			}
			for (int c = 1; c <= num; c++) {
				if (c == 1 || c == num || r == 1 || r == num) {
					System.out.print("* ");
				} else {
					System.out.print("  ");
				}
			}
			System.out.println();
		}
		
	}
}