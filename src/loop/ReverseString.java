package loop;

public class ReverseString {

	public static void main(String[] args) {
		// first way
		String str = "Abhinav";
		String rev1 = "";
		String rev2 = "";

		System.out.println(str.length());
		for (int i = str.length() - 1; i >= 0; i--) {
			rev1 = rev1 + str.charAt(i);
		}
		System.out.println(rev1);
		System.out.println("-------------------");

		// second way
		for (int j = 0; j < str.length(); j++) {
			rev2 = str.charAt(j) + rev2;
		}
		System.out.println(rev2);
	}

}
