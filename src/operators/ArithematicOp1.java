package operators;

public class ArithematicOp1 {

	public static void main(String[] args) {
		int a = 10;
		int b = 20;
		int c = 40;
		String s = "Abhinav";
		System.out.println("-------------Arihtematic Operatos-------------");
		System.out.println("Arihtematic Operatos(*,/,+,-,%)");
		
		System.out.println(a + b + c);
		System.out.println(a + b + c + s);
		System.out.println(a + b + c + s + a);
		System.out.println(a + b + c + s + a + b);
		System.out.println(a + b + c + s + a + b + c);
		System.out.println("-------------Arihtematic Operatos-------------");

		System.out.println(60 + c + 'A' + "Pratap" + 'S' + 100 + 'd');//A=65
		System.out.println('a');
		System.out.println('A' + 0);
		System.out.println('#' + 0);
		System.out.println('$' + 300);
		System.out.println(60 + c + 'A' + "Pratap" + 'S' + (100 + 40));
		System.out.println(2 + 2 * 2);
		System.out.println((2 + 2) * 2);

	}

}
