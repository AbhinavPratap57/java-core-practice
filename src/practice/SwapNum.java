package practice;

public class SwapNum {

	public static void main(String[] args) {
//		System.out.println("Swapping Number without temp ");
//		int a = 12;
//		int b = 15;
//		System.out.println("a=" + a + " b=" + b);
//		a = a + b;// 12+15=27
//		b = a - b;// 27-15=12
//		a = a - b;// 27-12=15
//		System.out.println("a=" + a + " b=" + b);
		
		System.out.println("Swapping Number with temp ");
		int a = 12;
		int b = 15;
		int temp=0;
		System.out.println("a=" + a + " b=" + b);
		temp= a ;
		a =  b;
		b = temp;
		System.out.println("a=" + a + " b=" + b);
	}

}
