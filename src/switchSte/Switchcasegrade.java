package switchSte;

public class Switchcasegrade {
	public static void main(String[] args) {
		char grade = 'C';
		switch (grade) {
		case 'A', 'a':
			System.out.println("Excellent result.");
			break;
		case 'B', 'b':
			System.out.println("good result.");
			break;
		case 'C', 'c':
			System.out.println("Average result.");
			break;
		case 'D', 'd':
			System.out.println("fail result.");
			break;
		default:
			System.out.println("Invalid Grade.");
		}
	}
}
