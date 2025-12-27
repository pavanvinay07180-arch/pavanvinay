package com.logicalstatements;

import java.util.Scanner;

public class ifelsemultiplestatements {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("enter your marks:");
		int marks=sc.nextInt();
		if (marks >= 40) {
			System.out.println("you are pass");
			System.out.println("you are eligible for next class");
			System.out.println("you are promoted to next class");
		}else {
			System.out.println("you are failed");
			System.out.println("better luck next time");
			System.out.println("all the best for the next time");
		}
		
	}

}
