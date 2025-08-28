package com.codegnan.fundamentals;
import java.util.Scanner;
public class StudentPassOrFail {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the student marks");
		float marks=sc.nextFloat();
		String result=marks>=35?"student is pass":"student is fail";
		System.out.println(result);
		sc.close();

	}

}
