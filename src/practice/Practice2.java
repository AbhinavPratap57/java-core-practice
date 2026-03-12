package practice;

public class Practice2 {

	public static void main(String[] args) {
		System.out.println("-----------------------");
int n=9;
int fact=1;
//int sum=0;
for(int i=1;i<=n;i++) {
	if(i%2==0) {
	fact*=i;
	}
//	if(fact%2==0) {
//		sum+=fact;
//	}
	//System.out.println(fact);

}
System.out.println("The factorial of "+n+" is "+fact);
//System.out.println("The factorial of "+n+" is "+sum);

//System.out.println("-----------------------");
//
//int n1=8;
//int sum=0;
//for(int i=0;i<=n1;i++) {
//	sum+=i;
//}
//System.out.println("The sum of "+n+ " is "+ sum);
}
}
