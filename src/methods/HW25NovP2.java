package methods;

//public class HW25NovP2 {
//	public static void sphere(double r1) {
//		System.out.println("Sphere Start... ");
//		double area1 = 4 * 3.14 * r1 * r1;
//		System.out.println("Surface Area of Sphere  - " + area1);
//		System.out.println("2.Write a java program create a method to find the volume of cylinder.");
//		cylinder(23, 4);
//		System.out.println("Sphere End... ");
//	}
//
//	public static void cylinder(double r2, double h) {
//		System.out.println("cylinder Start... ");
//		double vol = 3.14 * r2 * r2 * h;
//		System.out.println("The volume of cylinder   - " + vol);
//		System.out.println("3.Write a java program create a method to find the Area of ractangle.");
//		ractangle(3, 5);
//		System.out.println("cylinder End... ");
//	}
//
//	public static void ractangle(double l, double b) {
//		System.out.println("ractangle Start... ");
//		double area2 = l * b;
//		System.out.println(" Area of ractangle  - " + area2);
//		System.out.println("ractangle End... ");
//	}
//
//	public static void main(String[] args) {
//		System.out.println("------------------------Chain Method Call---------------------------  ");
//		System.out.println("Main Start... ");
//		System.out.println("1.Write a java program create a method to find the surface area of Sphere.");
//		sphere(34);
//		System.out.println("Main End... ");
//	}
//
//}
import java.util.Scanner;

public class HW25NovP2 {

	public static void sphere(double r1) {
		System.out.println("Sphere Start...");
		double area1 = 4 * 3.14 * r1 * r1;
		System.out.println("Surface Area of Sphere = " + area1);

		
		Scanner sc = new Scanner(System.in);
		System.out.println("\nEnter radius for Cylinder:");
		double r2 = sc.nextDouble();
		System.out.println("Enterheight for Cylinder:");
		double h = sc.nextDouble();
		cylinder(r2, h);
		
		System.out.println("Sphere End...");
	}

	public static void cylinder(double r2, double h) {
		System.out.println("Cylinder Start...");
		double vol = 3.14 * r2 * r2 * h;
		System.out.println("Volume of Cylinder = " + vol);

		Scanner sc = new Scanner(System.in);
		System.out.println("\nEnter length for Rectangle:");
		double l = sc.nextDouble();
		System.out.println("Enter breadth for Rectangle:");
		double b = sc.nextDouble();
		ractangle(l, b);
		
		System.out.println("Cylinder End...");
	}

	public static void ractangle(double l, double b) {
		System.out.println("Rectangle Start...");
		double area2 = l * b;
		System.out.println("Area of Rectangle = " + area2);
		System.out.println("Rectangle End...");
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("---------------- Chain Method with Scanner ----------------");
		System.out.println("Main Start...");

		System.out.println("Enter radius for Sphere:");
		double r1 = sc.nextDouble();

		sphere(r1);

		System.out.println("Main End...");
	}
}
