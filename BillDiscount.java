package com.codegnan.fundamentals;
import java.util.Scanner;
public class BillDiscount {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter bill amount");
		float billAmount=sc.nextFloat();
		float result=billAmount>=1000?(90f/100)*billAmount:billAmount;
		System.out.println(result);
		sc.close();

	}

}
