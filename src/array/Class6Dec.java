package array;

import java.util.Scanner;

public class Class6Dec {

	public static void main(String[] args) {
		System.out.println("----------------------------3D array------------------ user take input");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the total length of row array u like to create 3D :-   ");
		int rn = sc.nextInt();
		System.out.println("Enter the total length of row array u like to create 3D :-   ");
		int cn = sc.nextInt();
		System.out.println("Enter the total length of hight array u like to create 3D :-   ");
		int hn = sc.nextInt();
		int[][][] arr3D = new int[rn][cn][hn];
		System.out.println("----------------------");
//for loop to store the element in an array.
		for (int r = 0; r < rn; r++) {
			for (int c = 0; c < cn; c++) {
				for (int h = 0; h < hn; h++) {
					System.out.println("Enter ( " + r + " " + c + " " + h + "  )Element...");
					arr3D[r][c][h] = sc.nextInt();
				}
			}
		}
		System.out.println("----------------------");
//for loop to print the element in an array
		for (int r = 0; r < rn; r++) {
			for (int c = 0; c < cn; c++) {
				for (int h = 0; h < hn; h++) {
					System.out.print(arr3D[r][c][h] + " ");
				}
				System.out.println();

			}
			System.out.println();

		}
	}

}
