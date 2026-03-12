package methods;

public class SmallUperSpe {
	public static void main(String[] args) {
		String str = "Game Of Thorenc 5799 @#>/";
		int uCount = 0;
		int lCount = 0;
		int nCount = 0;
		int sCount = 0;
		for (int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);
			if (ch > 64 && ch <= 'Z') {
				uCount++;
			} else if (ch > 96 && ch <= 'z') {
				lCount++;

			} else if (ch > 47 && ch <= 57) {
				nCount++;

			} else {
				sCount++;
			}
		}
		System.out.println("Total Capital letter is :- " + uCount);
		System.out.println("Total Small letter is :- " + lCount);
		System.out.println("Total Number is :- " + nCount);
		System.out.println("Total Special Character is :- " + sCount);
	}
}
