package loop;

public class EvenNum {
	public static void main(String[] args) {
		System.out.println("---while---");
//		int i = 1;
//		while (i <= 10) {
//			if (i % 2 == 0)
//				System.out.println(i + "  Even number.");
//			i++;
//		}
//		System.out.println("---while---");
//		int k=1;
//
//		System.out.println("---do while---");
//		int j = 2;
//		do {
//			System.out.println(j + "   Even number.");
//			j += 2;
//		} while (j <= 10);

		int i = 80;
		while (i >= 60) {
			if (i % 2 == 1)
				System.out.println(i + "  odd number.");
			i--;
		}
		System.out.println("---while---");

		// second way
		int j = 79;
		while (j >= 60) {
			System.out.println(j + "  odd number.");
			j -= 2;
		}
	}

}
