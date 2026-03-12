package loop;

public class HWLoopWhileDo {

	public static void main(String[] args) {
		System.out.println("1)Write a java program to print 'A' to 'Z'.");
		// one way
		System.out.println("---------------------------while-----------------------");
		char c = 'A';
		while (c <= 'Z') {
			System.out.println(c);
			c++;
		}
		System.out.println("-----------------------------do while-----------------");
		char d = 'A';
		do {
			System.out.println(d);
			d++;
		} while (d <= 'Z');

		// second way
		System.out.println("---------------------------while-----------------------");
		int i = 65;
		while (i <= 90) {
			System.out.println((char) i);
			i++;
		}
		System.out.println("-----------------------------do while-----------------");
		int j = 65;
		do {
			System.out.println((char) j);
			j++;
		} while (j <= 90);
    
		System.out.println("2)Write a java program to print number from 150 to 100.");
		System.out.println("-------------------while--------------");
		int a1 = 150;
		while (a1 >= 100) {
			System.out.println(a1);
			a1--;
		}
		System.out.println("-------------------do while------------");
		int b1 = 150;
		do {
			System.out.println(b1);
			b1--;
		} while (b1 >= 100);

		System.out.println("3)Write a java program to print Even number from 1 to 20 to reverse order.");
		// one way
		System.out.println("-------------------while--------------");
		int i1 = 20;
		while (i1 >= 1) {
			if (i1 % 2 == 0)
				System.out.println(i1 + "  even number.");
			i1--;
		}
		System.out.println("-------------------do while------------");
		int j1 = 20;
		do {
			if (j1 % 2 == 0)
				System.out.println(j1 + "  even number.");
			j1--;
		} while (j1 >= 1);

		// second way
		System.out.println("-------------------while--------------");
		int k1 = 20;
		while (k1 >= 1) {
			System.out.println(k1 + "  even number.");
			k1 -= 2;
		}
		System.out.println("-------------------do while------------");
		int l1 = 20;
		do {
			System.out.println(l1 + "   even number.");
			l1 -= 2;
		} while (l1 >= 1);
		System.out.println("4)Write a java program to print 'z' to 'a'.");
		// one way
		System.out.println("---------------------------while-----------------------");
		char c1 = 'z';
		while (c1 >= 'a') {
			System.out.println(c1);
			c1--;
		}
		System.out.println("-----------------------------do while-----------------");
		char d1 = 'z';
		do {
			System.out.println(d1);
			d1--;
		} while (d1 >= 'a');

		// second way
		System.out.println("---------------------------while-----------------------");
		char e1 = 122;
		while (e1 >= 97) {
			System.out.println((char) e1);
			e1--;
		}
		System.out.println("-----------------------------do while-----------------");
		char f1 = 122;
		do {
			System.out.println((char) f1);
			f1--;
		} while (f1 >= 97);

		System.out.println("5)Write a java program to print Odd number from 50 to 0.");
		// one way
		System.out.println("---while---");
		int i2 = 50;
		while (i2 >= 0) {
			if (i2 % 2 == 1)
				System.out.println(i2 + "  odd number.");
			i2--;
		}
		System.out.println("---do while---");
		int j2 = 50;
		do {
			if (j2 % 2 == 1)
				System.out.println(j2 + "  odd number.");
			j2--;
		} while (j2 >= 0);

		// second way
		System.out.println("---while---");
		int k2 = 49;
		while (k2 >= 0) {
			System.out.println(k2 + "  odd number.");
			k2 -= 2;
		}
		System.out.println("---do while---");
		int l2 = 49;
		do {
			System.out.println(l2 + "   odd number.");
			l2 -= 2;
		} while (l2 >= 0);

		System.out.println("6)Write a java program to print number which are divisible by 3 from 30 to 60.");
		int i3 = 30;
		while (i3 <= 60) {
			if (i3 % 3 == 0)
				System.out.println(i3 + "  divisible by 3.");
			i3++;
		}
		System.out.println("---do while---");
		int j3 = 30;
		do {
			if (j3 % 3 == 0)
				System.out.println(j3 + " divisible by 3.");
			j3++;
		} while (j3 <= 60);
		// second way
		System.out.println("---while---");
		int k3 = 30;
		while (k3 <= 60) {
			System.out.println(k3 + "  divisible by 3.");
			k3 += 3;
		}
		System.out.println("---do while---");
		int l3 = 30;
		do {
			System.out.println(l3 + "   divisible by 3.");
			l3 += 3;
		} while (l3 <= 60);
		System.out.println("7)Write a java program to print number which are divisible by 5 from 100 to 30.");
		int i4 = 100;
		while (i4 >= 30) {
			if (i4 % 5 == 0)
				System.out.println(i4 + "  divisible by 5.");
			i4--;
		}
		System.out.println("---do while---");
		int j4 = 100;
		do {
			if (j4 % 5 == 0)
				System.out.println(j4 + " divisible by 5.");
			j4--;
		} while (j4 >= 30);
		// second way
		System.out.println("---while---");
		int k4 = 100;
		while (k4 >= 30) {
			System.out.println(k4 + "  divisible by 5.");
			k4 -= 5;
		}
		System.out.println("---do while---");
		int l4 = 100;
		do {
			System.out.println(l4 + "   divisible by 5.");
			l4 -= 5;
		} while (l4 >= 30);

	}

}
