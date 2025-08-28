package com.codegnan.fundamentals;
import java.util.Scanner;
public class GreaterOfNumbers {
	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter num1");
	float num1=sc.nextFloat();
	System.out.println("Enter num2");
	float num2=sc.nextFloat();
	String result=num1>num2?"num1 is greater than num2":"num2 is greater than num1";
	System.out.println(result);
	sc.close();

	}

}
