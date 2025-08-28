package com.codegnan.fundamentals;
import java.util.Scanner;
public class MonthlyIntrest {

	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter the amount");
	float principal=sc.nextFloat();
	System.out.println("enter the time in months:");
	int time=sc.nextInt();
	System.out.println("enter the interst:");
	float intrest=sc.nextFloat();
	float intrestAmount=principal*(time/12)*intrest/100;
	System.out.println("Rate of intrest:"+intrestAmount);
	sc.close();
	}

}
