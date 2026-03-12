package array;

public class Class8Dec {
	
	//Linear Search
//	public static int linearSearch(int[] arr, int key) {
//		for (int i = 0; i < arr.length; i++) {
//			if (arr[i] == key) {
//				return i;
//			}
//		}
//		return -1;
//	}
//	public static void main(String[] args) {
//		System.out.println("-------------LinearSearch-------------");
//		System.out.println("Main start");
//		int[] arr = { 12, 323, 3434, 432, 2323, 32423, 2, 432 };
//		int key = 432;
//
//		int ans = linearSearch(arr, key);
//		if (ans >= 0) {
//			System.out.println(key + " is found in index " + ans);
//		} else {
//			System.out.println(key + " is not found in index " + ans);
//		}
//		System.out.println("Main end");
//	}

	
	//Binary Search
	public static int binarySearch(int[] arr, int key) {
		int start = 0, end = arr.length - 1;
		while (start <= end) {
			int mid = (start + end) / 2;
			if (arr[mid] == key) {
				return mid;
			} else if (arr[mid] < key) {
				start = mid + 1;
			} else if (arr[mid] > key) {
				end = mid - 1;
			}
		}
		return -1;
	}
	public static void main(String[] args) {
		System.out.println("-------------BinarySearch-------------");
		System.out.println("Main start");
		int[] arr = { 12, 323, 343, 432, 2323, 32423 };
		int key = 2323;
		int ans = binarySearch(arr, key);
		if (ans >= 0) {
			System.out.println(key + " is found in index " + ans);
		} else {
			System.out.println(key + " is not found in index " + ans);
		}
		System.out.println("Main end");
	}
}
