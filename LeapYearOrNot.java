package com.codegnan.fundamentals;
import java.util.Scanner;
public class LeapYearOrNot {

	public static void main(String[] args) {
Scanner sc=new Scanner(System.in);
System.out.println("Enter the year:");
int num=sc.nextInt();
String result=num%4==0?"it is leap year":"It is not a leap year";
System.out.println(result);
sc.close();
	}

}
