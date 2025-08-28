package com.codegnan.fundamentals;
import java.util.Scanner;
public class PositiveOrNegative {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number");
		int number=sc.nextInt();
		//String result=number>0?"It is positive number":"It is Negative Number";
		String result = number==0?"Number not positive and negative":(number>0?"It is positive number":"It is Negative Number");
		System.out.println(result);
		sc.close();

	}

}
