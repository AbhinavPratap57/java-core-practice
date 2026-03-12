package loop;

public class PalindromeOfString {

	public static void main(String[] args) {
		String str = "Abhinav";
		String rev1 = "";
		for (int i = 0; i < str.length(); i++) {
			rev1 =  str.charAt(i)+rev1;
		}
		System.out.println("Reverse is --" + rev1);
		if (str.equalsIgnoreCase(rev1)) {
			System.out.println(rev1 + " is Palindrome.");
		} else {
			System.out.println(rev1 + " is not Palindrome.");

		}
	}

}
