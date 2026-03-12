package array;

public class Class5Dec {

	public static void main(String[] args) {
		System.out.println("1.WAJP to find the even number an array..");
		int[] arr = { 20, 55, 50, 35, 10, 15, 30 ,40};
		int sum = 0;
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] % 2 == 0) {
				sum = sum + arr[i];
			}
		}
		System.out.println("Sum of the Odd element of an array :- "+sum);

			System.out.println("2.WAJP to find the even number an array..");
			int[] arr1 = { 20, 45, 55, 50, 35, 10, 30 };
			int sum1 = 0;
			for (int i = 0; i < arr1.length; i++) {
				if (arr1[i] % 2 == 1) {
					sum1 = sum1 + arr1[i];
				}
			}
			System.out.println("Sum of the odd element of an array :- "+sum1);
	
	
	System.out.println("3.WAJP to find the sum of even index an array..");
	int[] arr2 = { 20, 45, 55, 50, 35, 10, 30 };
	int sum2 = 0;
	for (int i = 0; i < arr2.length; i++) {
		if (i % 2 == 0) {
			sum2 = sum2 + arr2[i];
		}
	}
	System.out.println("Sum of the even index of an array :- "+sum2);
}

}
