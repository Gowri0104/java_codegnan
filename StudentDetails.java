package com.codegnan.fundamentals;
import java.util.Scanner;
public class StudentDetails {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the name:");
		String name=sc.nextLine();
		System.out.println("Roll Number:");
		int rollNumber=sc.nextInt();
		System.out.println("Enter the age:");
		int age=sc.nextInt();
		sc.nextLine();
		System.out.println("Enter the grade:");
		String grade=sc.nextLine();
		
		System.out.println("Student details:");
		System.out.println("Name of the student:"+name);
		System.out.println("Roll Number:"+rollNumber);
		System.out.println("Age of the student is :"+age);
		System.out.println("Grade:"+grade);
		sc.close();
		

	}

}
