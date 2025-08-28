package com.codegnan.fundamentals;
import java.util.Scanner;
public class EvenOrNot {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the num:");
		int num=sc.nextInt();
		String result=num%2==1?"it is odd num":"It is even num";
		System.out.println(result);
		sc.close();
	}

}
