package array;

import java.util.Scanner;

public class Class6MaxiNum {

	public static void main(String[] args) {
		System.out.println("----------------------------2D array------------------ user take input");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the total length of row array u like to create 2D :-   ");
		int rn = sc.nextInt();
		System.out.println("Enter the total length of row array u like to create 2D :-   ");
		int cn = sc.nextInt();
		int[][] arr2D = new int[rn][cn];
		System.out.println("----------------------");
//for loop to store the element in an array.
		for (int r = 0; r < rn; r++) {
			for (int c = 0; c < cn; c++) {
				System.out.println("Enter ( " + r + " " + c + "  )Element...");
				arr2D[r][c] = sc.nextInt();
			}
		}
		System.out.println("----------------------");
		int max=arr2D[0][0];
		int min=arr2D[0][0];
//for loop to print the element in an array
		for (int r = 0; r < rn; r++) {
			for (int c = 0; c < cn; c++) {
				System.out.print(arr2D[r][c]+" ");
				if(arr2D[r][c]>max) {
					max=arr2D[r][c];
				}
				if(arr2D[r][c]<min) {
					min=arr2D[r][c];
				}
			}
			System.out.println();
		}
		System.out.println("Maximun number in 2d array "+ max);
		System.out.println("Minimun number in 2d array "+ min);
	}

}


