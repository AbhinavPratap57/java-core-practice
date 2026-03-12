package loop;

public class HomeWorkLoop2 {

	public static void main(String[] args) {
		System.out.println("1)Write a java program to print Odd number from 1 to 10.");
		// one way
		System.out.println("---while---");
		int i = 1;
		while (i <= 10) {
			if (i % 2 == 1)
				System.out.println(i + "  odd number.");
			i++;
		}
		System.out.println("---do while---");
		int j = 1;
		do {
			if (j % 2 == 1)
				System.out.println(j + "  odd number.");
			j++;
		} while (j <= 10);

	//second way
		System.out.println("---while---");
		int k = 1;
		while (k <= 10) {
				System.out.println(k + "  odd number.");
			k+=2;
		}
		System.out.println("---do while---");
		int l = 1;
		do {
			System.out.println(l + "   odd number.");
			l += 2;
		} while (l <= 10);

		System.out.println("2)Write a java program to print number from -100 to -200.");
		
				System.out.println("---while---");
				int a = -100;
				while (a >= -200) {
						System.out.println(a);
					a--;
				}
				System.out.println("---do while---");
				int b = -100;
				do {
						System.out.println(b);
					b--;
				} while (b >= -200);
				
				System.out.println("3)Write a java program to print number from -100 to -200.");
				System.out.println("---while---");
				int a1 = -500;
				while (a1 >= -800) {
						System.out.println(a1);
					a1--;
				}
				System.out.println("---do while---");
				int b1 = -500;
				do {
						System.out.println(b1);
					b1--;
				} while (b1 >= -800);

		System.out.println("4)Write a java program to print Odd number from 1 to 10.");
		// one way
		System.out.println("---while---");
		int i1 = 50;
		while (i1 >= 30) {
			if (i1 % 2 == 1)
				System.out.println(i1 + "  odd number.");
			i1--;
		}
		System.out.println("---do while---");
		int j1 = 50;
		do {
			if (j1 % 2 == 1)
				System.out.println(j1 + "  odd number.");
			j1--;
		} while (j1 >= 30);

		// second way
		System.out.println("---while---");
		int k1 = 49;
		while (k1 >= 30) {
			System.out.println(k1 + "  odd number.");
			k1 -= 2;
		}
		System.out.println("---do while---");
		int l1 = 49;
		do {
			System.out.println(l1 + "   odd number.");
			l1 -= 2;
		} while (l1 >= 30);

	System.out.println("5)Write a java program to print number which are divisible by 5 from 50 to 100.");
	int i2 = 50;
	while (i2<= 100) {
		if (i2 % 5== 0)
			System.out.println(i2 + "  divisible by 5.");
		i2++;
	}
	System.out.println("---do while---");
	int j2 = 50;
	do {
		if (j2 % 5 == 0)
			System.out.println(j2 + " divisible by 5.");
		j2++;
	} while (j2 <=100);
	//second way
	System.out.println("---while---");
	int k2 = 50;
	while (k2 <= 100) {
			System.out.println(k2 + "  divisible by 5.");
		k2+=5;
	}
	System.out.println("---do while---");
	int l2 = 50;
	do {
		System.out.println(l2+ "   divisible by 5.");
		l2 += 5;
	} while (l2 <= 100);

		System.out.println("6)Write a java program to print number which are divisible by 6 from 60 to 1.");
		int i3 = 60;
		while (i3>= 1) {
			if (i3 % 6== 0)
				System.out.println(i3 + "  divisible by 6.");
			i3--;
		}
		System.out.println("---do while---");
		int j3 = 60;
		do {
			if (j3 %6 == 0)
				System.out.println(j3 + " divisible by 6.");
			j3--;
		} while (j3 >=1);
		//second way
		System.out.println("---while---");
		int k3 = 60;
		while (k3 >= 1) {
				System.out.println(k3 + "  divisible by 6.");
			k3-=6;
		}
		System.out.println("---do while---");
		int l3 = 60;
		do {
			System.out.println(l3+ "   divisible by 6.");
			l3 -= 6;
		} while (l3 >= 1);
	
	}

}
