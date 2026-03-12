package operators;

import java.util.Scanner;

public class AssignmentOp {

	public static void main(String[] args) {
		System.out.println("-------------Logical Operatos-------------");

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the value of a =");
		int a = sc.nextInt();
		System.out.println("Enter the value of b =");
		int b = sc.nextInt();
		System.out.println("Enter the value of c =");
		int c = sc.nextInt();
		System.out.println("Enter the value of d =");
		int d = sc.nextInt();
		System.out.println("Enter the value of e =");
		int e = sc.nextInt();
		System.out.println(a += 50);
		System.out.println(b -= 266);
		System.out.println(c *= 4);
		System.out.println(d / 6);
		System.out.println(e /= 3);
		System.out.println(a);
		System.out.println(b);
		System.out.println(c);
		System.out.println(d);
		System.out.println(e);
		System.out.println("------------Example 2----------");
		System.out.println(a += 50);
		System.out.println(b *= 4);
		System.out.println(c + (a + b));
		System.out.println(c += 100);
		System.out.println(b -= 30);
		System.out.println("------------Example 2----------");
		int f = (a + b) + (c * 5);
		int g = f * 5;
		System.out.println(f);
		System.out.println(f *= 4);
		System.out.println(g);
		System.out.println(g + 34);
		System.out.println(342 + 434 - 342 - 42 * 23 / 43 + g);

	}

}
