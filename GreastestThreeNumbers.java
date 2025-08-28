package com.codegnan.fundamentals;
import java.util.Scanner;
public class GreastestThreeNumbers {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number1:");
		int number1=sc.nextInt();
		System.out.println("Enter tne number2");
		int number2=sc.nextInt();
		System.out.println("Enter the number3:");
		int number3=sc.nextInt();
		String result=number1>number2?"number1 is greater":(number2>number3)?"number2 is greater":(number3>number1)?"number3 is greater":(number2>number1)?"number2 is greater":(number1>number3)?"number1 is greater":"number3 is greater";
		System.out.println(result);
		sc.close();
		


	}

}
