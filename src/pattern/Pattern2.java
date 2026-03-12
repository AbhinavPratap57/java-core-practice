package pattern;

import java.util.Scanner;

public class Pattern2 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number :- ");
		int num = sc.nextInt();

		System.out.println("Pattern :-1 ");
		for (int i = 1; i <= num; i++) {
			for (int j = 1; j <= i; j++) {
				System.out.print(" *");
			}
			System.out.println(" ");
		}

		System.out.println("Pattern :-2(a) ");
		// one way--reverse
		for (int i = 1; i <= num; i++) {
			for (int j = i; j <= num; j++) {
				System.out.print(" *");
			}
			System.out.println(" ");
		}

		System.out.println("Pattern :-2(b) ");
		// Second way--reverse
		for (int i = num; i >= 1; i--) {
			for (int j = 1; j <= i; j++) {
				System.out.print(" *");
			}
			System.out.println(" ");
		}

		System.out.println("Pattern :- 3 ");
		for (int i = 1; i <= num; i++) {
			for (int j = 1; j <= i; j++) {
				System.out.print(j);
			}
			System.out.println(" ");
		}
		for (int i = num; i >= 1; i--) {
			for (int j = 1; j <= i; j++) {
				System.out.print(j);
			}
			System.out.println(" ");
		}

		System.out.println("Pattern :- 4");
		for (int i = 1; i <= num; i++) {
			for (int j = 1; j <= num; j++) {
				System.out.print(" *");
			}
			System.out.println(" ");
		}

		System.out.println("Pattern :- 4  Alphabet Triangle ");
		for (int i = 1; i <= num; i++) {
			char ch = 'A';
			for (int j = 1; j <= i; j++) {
				System.out.print(ch++ + " ");
			}
			System.out.println(" ");
		}

		System.out.println("Pattern :-   0–1 Triangle ");
		for (int i = 1; i <= num; i++) {
			for (int j = 1; j <= i; j++) {
				if ((i + j) % 2 == 0) {
					System.out.print(" 1 ");
				} else {
					System.out.print(" 0 ");
				}
			}
			System.out.println(" ");
		}

		System.out.println("Pattern :- Hollow Square");
		for (int i = 1; i <= num; i++) {
			for (int j = 1; j <= num; j++) {
				if (i==1 ||j==1||i==num||j==num){
					System.out.print("*");
				}else {
					System.out.print(" ");
	
				}
			}
			System.out.println();
		}

		System.out.println("Pattern :- 5 ");
		for (int i = 1; i <= num; i++) {
			for (int j = num; j >= i; j--) {
				System.out.print(j + " ");
			}
			System.out.println(" ");
		}
		
		System.out.println("Pattern :- 6 ");
		for (int i = num; i >= 1; i--) {
			for (int j = num; j >= i; j--) {
				System.out.print(j + " ");
			}
			System.out.println(" ");
		}
		
		System.out.println("Pattern :- 7 ");
		for (int i = 1; i <= num; i++) {
			for (int j = num; j >= i; j--) {
				System.out.print(i + " ");
			}
			System.out.println(" ");
		}

		System.out.println("Pattern :-8  ");
		for (int i = num; i >= 1; i--) {
			for (int j = num; j >= i; j--) {
				System.out.print(i + " ");
			}
			System.out.println(" ");
		}
		System.out.println("Pattern :-9 ");
		for (int i = num; i >= 1; i--) {
			for (int j = 1; j <= i; j++) {
				System.out.print(i+" ");
			}
			System.out.println(" ");
		}

		System.out.println("Pattern :- 10 ");
		for (int i = 1; i <= num; i++) {
			for (int j = 1; j <= i; j++) {
				System.out.print(j + " ");
			}
			System.out.println(" ");
		}
		for (int i = 1; i <= num; i++) {
			for (int j = num; j >= i; j--) {
				System.out.print(j + " ");
			}
			System.out.println(" ");
		}

		System.out.println("Pattern :- 11 (a)");
		for (int i = 1; i <= num; i++) {
			for (int j = num - 1; j >= i; j--) {
				System.out.print(" ");
			}
			for (int k = 1; k <= i; k++) {
				System.out.print(k);
			}
			System.out.println(" ");

		}
		System.out.println("Pattern :- 11 (b)");
		for (int i = 1; i <= num; i++) {
			for (int j = num - 1; j >= i; j--) {
				System.out.print(" ");
			}
			for (int k = 1; k <= i; k++) {
				System.out.print(i);
			}
			System.out.println(" ");

		}
		System.out.println("Pattern :- 11 (c)");
		for (int i = 1; i <= num; i++) {
			for (int j = num - 1; j >= i; j--) {
				System.out.print(" ");
			}
			for (int k = 1; k <= i; k++) {
				System.out.print(k);
			}
			System.out.println(" ");

		}
	
		System.out.println("Pattern :- 12(a) ");
		for (int i = 1; i <= num; i++) {
			for (int j =2; j <= i; j++) {
				System.out.print(" ");
			}
			for (int j =num; j >= i; j--) {
				System.out.print(j);
			}
			System.out.println();

		}
		System.out.println("Pattern :- 12(b) ");
		for (int i = 1; i <= num; i++) {
			for (int j =2; j <= i; j++) {
				System.out.print(" ");
			}
			for (int j =num; j >= i; j--) {
				System.out.print(i);
			}
			System.out.println();

		}
		System.out.println("Pattern :- 12(c)");
		for (int i = num; i >= 1; i--) {
			for (int j = num - 1; j >= i; j--) {
				System.out.print(" ");
			}
			for (int k = 1; k <= i; k++) {
				System.out.print(i);
			}
			System.out.println(" ");

		}
		System.out.println("Pattern :- 13");

		for (int i = 1; i <= num; i++) {
			for (int j = 1; j <= i; j++) {
				System.out.print(j);
			}
			for (int k = 1; k <= i; k++) {
				System.out.print(k);
			}
			System.out.println();

		}
		System.out.println("Pattern :- 14");
		for (int i = 1; i <= num; i++) {
			for (int j =1; j <= i; j++) {
				System.out.print(" ");
			}
			for (int k = 1; k <= i; k++) {
				System.out.print(k);
			}
			System.out.println(" ");
		}
		System.out.println("Pattern :- 15 --Floyd’s Triangle");
		
		 int num1 = 1;
		for (int i = 1; i <= num; i++) {
			for (int j = 1; j <= i; j++) {
				System.out.print(num1++ + " ");
			}
			System.out.println(" ");

		}
		
		System.out.println("Pattern :- 16 --pyramid");

		for (int i = 1; i <=num; i++) {
			for (int j = i; j <num; j++) {
				System.out.print("   ");
			}
			for (int j = 1; j <=2*i-1; j++) {
				System.out.print(" * ");
			}
			System.out.println(" ");
		}
		for (int i = num-1; i >=1; i--) {
			for (int j = i; j <num; j++) {
				System.out.print("   ");
			}
			for (int j = 1; j <=2*i-1; j++) {
				System.out.print(" * ");
			}
			System.out.println(" ");
		}
		
		System.out.println("Pattern :- 17");

		for (int i = 1; i <=num; i++) {
			for (int j = i; j <num; j++) {
				System.out.print("   ");
			}
			for (int j = 1; j <=2*i-1; j++) {
				System.out.print(" "+j+" ");
			}
			System.out.println(" ");
		}
		for (int i = num-1; i >=1; i--) {
			for (int j = i; j <num; j++) {
				System.out.print("   ");
			}
			for (int j = 1; j <=2*i-1; j++) {
				System.out.print(" "+j+" ");
			}
			System.out.println(" ");
		}

		System.out.println("Pattern :- 18");

		for (int i = 1; i <=num; i++) {
			for (int j = i; j <num; j++) {
				System.out.print("   ");
			}
			for (int j = 1; j <=i; j++) {
				System.out.print(" 1 ");
			}
			System.out.println(" ");
		}
		for (int i = num-1; i >=1; i--) {
			for (int j = i; j <num; j++) {
				System.out.print("   ");
			}
			for (int j = 1; j <=i; j++) {
				System.out.print(" 1 ");
			}
			System.out.println(" ");
		}

		System.out.println("Pattern :- 19");

		for (int i = 1; i <= num; i++) {
			for (int j = i; j < num; j++) {
				System.out.print("   ");
			}
			for (int j = 1; j <= i; j++) {
				System.out.print(i);
			}
			System.out.println(" ");
		}
		for (int i = num - 1; i >= 1; i--) {
			for (int j = i; j < num; j++) {
				System.out.print("   ");
			}
			for (int j = 1; j <= i; j++) {
				System.out.print(" 1 ");
			}
			System.out.println(" ");
		}
		System.out.println("Pattern :-  Hollow Triangle ");
		
				for (int i = 1; i <= num; i++) {
					for (int j =i ; j< num; j++) {
						System.out.print(" ");
					}
					for (int j = 1; j <= (2*i-1); j++) {
						if(j==1||j==(2*i-1)||i==num)
						System.out.print("*");
						else
							System.out.print(" ");
					}
					System.out.println(" ");
				}
		System.out.println("Pattern :- Butterfly Pattern");
		for (int i = 1; i <= num; i++) {
			for (int j = 1; j <= i; j++)
				System.out.print("*");
			for (int j = i; j <num; j++)
				System.out.print("  ");
			for (int j = 1; j <= i; j++)
				System.out.print("*");
			System.out.println(" ");
		}
		for (int i = num; i >= 1; i--) {
			for (int j = 1; j <= i; j++)
				System.out.print("*");
			for (int j = i; j < num; j++)
				System.out.print("  ");
			for (int j = 1; j <= i; j++)
				System.out.print("*");
			System.out.println(" ");
		}
	}
}
