package practice;

public class ArrayPra {

	public static void main(String[] args) {
int[] arr= {12,56,23,43,54,65,76,87,32,55,1,23};
int min=arr[0];
for(int i=0;i<arr.length;i++) {
	if(arr[i]<min) {
		min=arr[i];
	}
}
System.out.println("Mininum Number :- "+min);
System.out.println("-------------------------------");
int max=arr[0];
for(int i=0;i<arr.length;i++) {
	if(arr[i]>max) {
		max=arr[i];
	}
}
System.out.println("Maximum Number :- "+max);
System.out.println("-------------------------------");
int[] arr1= {1,2,1,1,1,1,2,2,2,3,3,3,3,3,3,4,4,5,4,4,4,4,5,5,5,5,5,5};
int key=6;
System.out.println("1-5 key");
if(key>=0 && key<=5) {
	int count=0;
for(int i=0;i<arr1.length;i++) {
	if(arr1[i]==key) {
		count++;
	}
}
System.out.println( "repeatation= "+count);
}
else {
	System.out.println("Invalid");
}
	}

}
