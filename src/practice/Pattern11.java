
package practice;

public class Pattern11 {

	public static void main(String[] args) {
int rn=11;
int cn=11;

System.out.println("-------------1----------------");
for(int r=1;r<=rn;r++) {
	for(int c=1;c<=cn;c++) {
		if(r==rn||c==1||c==r) {
			System.out.print("* ");
		}else {
			System.out.print("  ");
		}
	}
	System.out.println();
}
System.out.println("--------------2---------------");
for(int r=1;r<=rn;r++) {
	for(int c=1;c<=cn;c++) {
		if(r==1||c==cn||c==r) {
			System.out.print("* ");
		}else {
			System.out.print("  ");
		}
	}
	System.out.println();
}
System.out.println("--------------3---------------");
for(int r=1;r<=rn;r++) {
	for(int c=1;c<=cn;c++) {
		if(r==1||c==1||r+c==rn+1) {
			System.out.print("* ");
		}else {
			System.out.print("  ");
		}
	}
	System.out.println();
}
System.out.println("--------------4---------------");
for(int r=1;r<=rn;r++) {
	for(int c=1;c<=cn;c++) {
		if(r==rn||c==cn||c+r==rn+1) {
			System.out.print("* ");
		}else {
			System.out.print("  ");
		}
	}
	System.out.println();
}
System.out.println("--------------5---------------");
for(int r=1;r<=rn;r++) {
	for(int c=1;c<=cn;c++) {
		if(r==1||r==rn||c==1||c==cn) {
			System.out.print("* ");
		}else {
			System.out.print("  ");
		}
	}
	System.out.println();
}
System.out.println("--------------5A---------------");
for(int r=1;r<=rn;r++) {
	for(int c=1;c<=cn;c++) {
		if(r==1||r==rn||c==1||c==cn||c==(cn+1)/2 &&r==(rn+1)/2) {
			System.out.print("* ");
		}else {
			System.out.print("  ");
		}
	}
	System.out.println();
}
System.out.println("--------------6---------------");
for(int r=1;r<=rn;r++) {
	for(int c=1;c<=cn;c++) {
		if(r==1||r==rn||c==1||c==cn||c==r||r+c==rn+1) {
			System.out.print("* ");
		}else {
			System.out.print("  ");
		}
	}
	System.out.println();
}
System.out.println("--------------7---------------");
for(int r=1;r<=rn;r++) {
	for(int c=1;c<=cn;c++) {
		if(r==rn||c==r &&  r > (rn / 2) + 1 ||r+c==rn+1 && r > (rn / 2) ) {
			System.out.print("* ");
		}else {
			System.out.print("  ");
		}
	}
	System.out.println();
}System.out.println("--------------8---------------");
for(int r=1;r<=rn;r++) {
	for(int c=1;c<=cn;c++) {
		if(r==1||c==r &&  r < (rn / 2) + 1 ||r+c==rn+1 && r < (rn / 2) +2) {
			System.out.print("* ");
		}else {
			System.out.print("  ");
		}
	}
	System.out.println();
}

	}

}
