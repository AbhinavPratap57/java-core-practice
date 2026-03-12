package array;

public class ArrayClass2 {

	public static void main(String[] args) {
String[] str= {"Abhinav","Ashish","Shubham","Amit","Akash"};
System.out.println("Total Element in this array :-  "+str.length);

System.out.println(str[0]);
System.out.println(str[4]);
System.out.println("----------------------------");
for(int i=0;i<str.length;i++) {
	System.out.println(i+"-->"+str[i]);
}
	}

}
