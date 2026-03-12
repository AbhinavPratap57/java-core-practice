package nestedIf;

import java.util.Scanner;

public class InstaIdSc {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your Email ID :- ");
		String email = sc.next();
		System.out.println("Enter your Password :- ");
		int pass = sc.nextInt();
		if (email.equals("abhinavpratap123@gmail.com")) {
			if (pass == 2222) {
				System.out.println("Login Successful.");
			} else {
				System.out.println("Wrong Password.");
			}
		} else {
			System.out.println("Invalid Email Id.");
		}
	}

}
