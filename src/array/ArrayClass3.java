package array;

import java.util.Scanner;

public class ArrayClass3 {

	public static void main(String[] args) {
//		System.out.println("1.WAJP TO FIND THE MAXIMUN NUMBER OF ARRAY");
//		int[] arr = { 12, 13, 424, 4234, 5345, 545435, 534 };
//		int max = arr[arr.length-1];
//		for (int i = arr.length-1; i >= 0; i--) {
//			if (arr[i] > max) {
//				max = arr[i];
//			}
//		}
//		System.out.println(max);
//		System.out.println("1.WAJP TO FIND THE MAXIMUN NUMBER OF ARRAY");
//		int[] arr = { -21312, -13, -424, -4234, -5345, -545435, -534 };
//		int max = arr[0];
//		for (int i =0; i <arr.length; i++) {
//			if (arr[i] > max) {
//				max = arr[i];
//			}
//		}
//		System.out.println(max);
//	}
//	System.out.println("2.WAJP TO FIND THE MINIMUN NUMBER OF ARRAY");
//	int[] arr = { 312, 13, 24, 234, 345, 435, 34 };
//	int min = arr[0];
//	for (int i =0; i <arr.length; i++) {
//		if (arr[i] < min) {
//			min = arr[i];
//		}
//	}
//	System.out.println(min);

		System.out.println("3.WAJP TO FIND Number occurence of given key element NUMBER OF an ARRAY");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the key of pipe num  1 to 5 :- ");
		int[] pipe = { 1, 4, 2, 1, 3, 4, 1, 3, 4, 1, 4, 1, 3, 2, 1, 2, 3, 1, 2, 3, 1, 2, 1, 5, 5, 5, 5, 5, 5, 5, 3, 2,3, 2, 2, 2 };
		int key = sc.nextInt();
		if (key > 0 && key < 6) {
			int count = 0;
			for (int i = 0; i < pipe.length; i++) {
				if (pipe[i] == key) {
					count++;
				}
			}
			System.out.println(key + "  is the  Number occurence of given key element " + count + " times.");
		} else {
			System.out.println(key + " This size of pipe not avilable....  ");
		}
	}

}
