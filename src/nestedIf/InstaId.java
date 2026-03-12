package nestedIf;

public class InstaId {

	public static void main(String[] args) {
		String email = "abhinavpratap123@gmail.com";
		int pass = 2222;
		if (email == "abhinavpratap123@gmail.com") {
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
