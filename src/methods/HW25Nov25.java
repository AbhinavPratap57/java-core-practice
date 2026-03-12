package methods;

import java.util.Scanner;

public class HW25Nov25 {
	public static void sphere(double r1) {
		System.out.println("Sphere Start... ");
		double area1 = 4 * 3.14 * r1 * r1;
		System.out.println("Surface Area of Sphere  - " + area1);
		System.out.println("Sphere End... ");
	}
	public static void cylinder(double r2, double h) {
		System.out.println("cylinder Start... ");
		double vol = 3.14 * r2 * r2 * h;
		System.out.println("The volume of cylinder   - " + vol);
		System.out.println("cylinder End... ");
	}
	public static void ractangle(double l, double b) {
		System.out.println("ractangle Start... ");
		double area2 = l * b;
		System.out.println(" Area of ractangle  - " + area2);
		System.out.println("ractangle End... ");
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("------------------------Sequence Method Call---------------------------  ");
		System.out.println("Main Start... ");
		System.out.println("1.Write a java program create a method to find the surface area of Sphere.");
		System.out.println("Enter the Radious of Sphere :- ");
		double r1 = sc.nextDouble();
		sphere(r1);
		System.out.println("2.Write a java program create a method to find the volume of cylinder.");
		System.out.println("Enter the Radious of cylinder :- ");
		double r2 = sc.nextDouble();
		System.out.println("Enter the hight of cylinder :- ");
		double h = sc.nextDouble();
		cylinder(r2,h);
		System.out.println("3.Write a java program create a method to find the Area of ractangle.");
		System.out.println("Enter the length of ractangle :- ");
		double l = sc.nextDouble();
		System.out.println("Enter the base of ractangle :- ");
		double b = sc.nextDouble();
		ractangle(l,b);
		System.out.println("Main End... ");
	}

}
