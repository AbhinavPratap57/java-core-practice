package practice;

public class Practice4 {

	public static void main(String[] args) {
     
		int n=5;
		for(int r=1;r<=n;r++) {
			for(int c=1;c<=r;c++) {
				System.out.print("* ");
			}
			System.out.println();
		}
	     System.out.println("------------------");
			int n1=5;
			for(int r=n1;r>=0;r--) {
				for(int c=1;c<=r;c++) {
					System.out.print("* ");
				}
				System.out.println();
			}
		     
	}

}
