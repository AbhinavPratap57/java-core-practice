package practice;

public class CapSmallCount {

	public static void main(String[] args) {
String s="Abhinav Pratap is 342323323421432325345Best";
int lcount=0;
int ucount=0;
int scount=0;
int ncount=0;
for(int i=0;i<s.length();i++) {
	char ch=s.charAt(i);
	if(ch>64&&ch<='Z') {
	ucount++;		
	}else if(ch>96&&ch<='z') {
		lcount++;		
		}
	else if(ch>45&&ch<=64) {
		ncount++;		
		}
	else {
		scount++;
	}
	
}
System.out.println("Upper case = "+ucount);
System.out.println("lower case = "+lcount);
System.out.println("Number case = "+ncount);
System.out.println("Special = "+scount);
	}

}
