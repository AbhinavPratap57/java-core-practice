package methods;

public class ReturnTypeParameter {
	public static void dolly() {
		
		System.out.println("1)Without Return type,without Parameter. ");
	}

	public static void square(int num) {
		System.out.println("2)Without Return type , with Parameter. ");
		int square = num * num;
		System.out.println("Square of the " + num + " is - " + square);
	}

	public static void main(String[] args) {
		dolly();
		square(12);

	}

}
