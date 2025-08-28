package com.codegnan.fundamentals;
import java.util.Scanner;
public class MonthlyCompoundIntrest {

	public static void main(String[] args) {
Scanner sc=new Scanner(System.in);
System.out.println("Enter amount");
double principal=sc.nextDouble();
System.out.println("Enter time in months:");
double time=sc.nextDouble();
System.out.println("Intrest");
double intrest=sc.nextDouble();
double months=time/12.0;
double compoundIntrest=principal*Math.pow(1+intrest/100,months)-principal;
System.out.println("Compound Interst:"+compoundIntrest);
sc.close();

	}

}
