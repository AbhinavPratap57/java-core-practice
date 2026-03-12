package array;

import java.util.Scanner;

public class Class5DecUser {

	public static void main(String[] args) {
//		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter the total length of array u like to create :-   ");
//		int size = sc.nextInt();
//		int[] arr = new int[size];
//		System.out.println("----------------------");
////for loop to store the element in an array.
//		for (int i = 0; i < arr.length; i++) {
//			System.out.println("Enter " + i + "  Element...");
//			arr[i] = sc.nextInt();
//
//		}
//		System.out.println("----------------------");
////for loop to print the element in an array
//		for (int i = 0; i < arr.length; i++) {
//			System.out.print(arr[i] + " ");
//
//		}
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
//for loop to print the element in an array
		for (int r = 0; r < rn; r++) {
			for (int c = 0; c < cn; c++) {
				System.out.print(arr2D[r][c]+" ");
			}
			System.out.println();
		}
	}
}
