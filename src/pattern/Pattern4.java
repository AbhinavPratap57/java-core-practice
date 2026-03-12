package pattern;

public class Pattern4 {

	public static void main(String[] args) {
		
		int n=5;
		
		for(int r=1; r<=n; r++) {
			
			for (int c=1; c<=r ;c++) {
				System.out.print("* ");
			}
			System.out.println();
		}
	
     for(int r=4; r>=1; r--) {
			
			for (int c=r; c>=1 ;c--) {
				System.out.print("* ");
			}
			System.out.println();
		}
		
	}
}
