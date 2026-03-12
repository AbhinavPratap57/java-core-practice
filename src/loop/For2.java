package loop;

public class For2 {

	public static void main(String[] args) {
		System.out.println("Main Start");
//		for (int i = 10; i >= 1; i--) {
//			System.out.println(i + "  for loop 2nd program.");
//		}
//		for(int i=-1;i>=-10;i--) {
//			System.out.println(i+ " for 3.");
//		}
//		for(int i=-50;i<=-30;i++) {
//			System.out.println(i+ " example 3.");
//		}
		for (int i = 1; i <= 10; i++) {
			if (i % 2 == 0) {
				System.out.println(i + "Even number.");
			}
		}
		System.out.println("Main End");

	}

}
