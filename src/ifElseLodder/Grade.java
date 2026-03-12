package ifElseLodder;

import java.util.Scanner;
public class Grade {

	public static void main(String[] args) {
		System.out.println("This code is prefrom by Abhinav Pratap");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your Grade :- ");
		String grade = sc.next();
		if(grade.equals("A") || grade.equals("a")) {
			System.out.println("Excellent");
		}else if(grade.equals("B") || grade.equals("b")) {
			System.out.println("Average");
		}else if(grade.equals("C") || grade.equals("c")) {
			System.out.println("Good");
		}else if(grade.equals("D") || grade.equals("d")) {
			System.out.println("Poor");
		}else if(grade.equals("E") || grade.equals("e")) {
			System.out.println("Fail");
		}
		else {
			System.out.println("Invalid given grade.");

		}

	}

}
