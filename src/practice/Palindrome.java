package practice;

public class Palindrome {

	public static void main(String[] args) {
		int n = 1221;
		int rev = 0;
		int temp = n;
		while (n > 0) {
			rev = (rev * 10) + (n % 10);
			n /= 10;
		}
		if (temp == rev) {
			System.out.println("Palindrame");
		} else {
			System.out.println("Not Palindrame");

		}
	}

}
