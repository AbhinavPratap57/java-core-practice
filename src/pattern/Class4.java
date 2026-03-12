package pattern;

public class Class4 {
	public static void pyramid(int n) {
		for (int r = 1; r <= n; r++) // outer loop
		{
			for (int s = 1; s <= (n - r); s++) {
				System.out.print("  ");
			}
			for (int c = 1; c <= 2 * r - 1; c++) {
				System.out.print("* ");
			}
			System.out.println();
		}
	}

	public static void main(String[] args) {
		int num = 4;
		System.out.println(" -----------------1C)pyramid 1----------------------- ");
		{
			System.out.println("Main Satrt");
			pyramid(9);
			System.out.println(" -----------------1C)pyramid 2----------------------- ");
			pyramid(8);
			System.out.println("Main End");

		}
		System.out.println(" -----------------1A)pyramid----------------------- ");
		for (int r = 1; r <= num; r++) // outer loop
		{
			for (int s = 1; s <= (num - r); s++) {
				System.out.print("  ");
			}
			for (int c = 1; c <= 2 * r - 1; c++) {
				System.out.print("* ");
			}
			System.out.println();
		}

		System.out.println(" -----------------1B)pyramid(reverse)----------------------- ");
		for (int r = num; r >= 1; r--) // outer loop ----reverse
		{
			for (int s = 1; s <= (num - r); s++) {
				System.out.print("  ");
			}
			for (int c = 1; c <= 2 * r - 1; c++) {
				System.out.print("* ");
			}
			System.out.println();
		}
		char ch = 'A';
		System.out.println(" -----------------1A)pyramid   ( A_Z)----------------------- ");
		for (int r = 1; r <= num; r++) // outer loop
		{
			for (int s = 1; s <= (num - r); s++) {
				System.out.print("  ");
			}
			for (int c = 1; c <= 2 * r - 1; c++) {
				System.out.print((ch++) + " ");
			}
			System.out.println();
		}
		int ch1 = 65;
		System.out.println(" -----------------1B)pyramid   ( A_Z)----------------------- ");
		for (int r = 1; r <= num; r++) // outer loop
		{
			for (int s = 1; s <= (num - r); s++) {
				System.out.print("  ");
			}
			for (int c = 1; c <= 2 * r - 1; c++) {
				System.out.print((ch1++) + " ");
			}
			System.out.println();
		}

		int num1 = 1;
		System.out.println(" -----------------1C) Floyds Triangle----------------------- ");
		for (int r = 1; r <= num; r++) {
			for (int s = 1; s <= (num - r); s++) {
				System.out.print("  ");
			}
			for (int c = 1; c <= 2 * r - 1; c++) {
				System.out.print((num1++) + " ");
			}
			System.out.println();
		}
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
		System.out.println(" -----------------Daimand----------------------- ");
		for (int r = 3; r <= num; r++) {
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
		
		System.out.println("-------------1A-----------------");
		int rn=15,cn=15;
		for (int r = 1; r <= rn; r++) {
			for (int c = 1; c <= cn; c++) {
				
				if (r == 1 ||r == rn || r == c|| r+c == rn+1 ||c==(rn + 1) / 2 &&r > (cn + 1) / 2) {
					System.out.print("* ");
				} else {
					System.out.print("  ");
				}
			}
			System.out.println();

		}
	}
}
