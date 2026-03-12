package operators;

public class LogicalOp {

	public static void main(String[] args) {
		int x = 10;
		int y = 20;

		System.out.println("-------------Logical Operatos-------------");
		System.out.println("Logical Operatos (&&(And),||(Or),!(Not))");
		System.out.println("-------Logical Operatos ---&&(And)-------");
		System.out.println(x > y && false);
		System.out.println(y == (100 - 4) && x == (57 + 23));
		System.out.println('A' == 65 && "Abhinav" != "Pratap");
		System.out.println('a' == 97 && "Abhi" == "Abhi");
		System.out.println("-------Logical Operatos ---||(Or)-------");
		System.out.println(50 <= x || 5 > 10);
		System.out.println(70 == 80 || true == false);
		System.out.println("Abhinav" == "Pratap" || 'A' == 65);
		System.out.println(false == false || (10+12)>=(40*4));
		System.out.println(55.55 > 55.54||true);

		System.out.println("-------Logical Operatos ---!(Not)-------");
		System.out.println( ! false);
		System.out.println('A' != 80);
		System.out.println(!('A' == 65));
		System.out.println(!('A' == 65 && "Abhinav" != "Pratap"));

	}

}
