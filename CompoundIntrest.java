package com.codegnan.fundamentals;
import java.util.Scanner;
public class CompoundIntrest {
	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter amount");
	double principal=sc.nextDouble();
	System.out.println("Enter time period:");
	float time=sc.nextFloat();
	System.out.println("Enter rate of intrest:");
	double rateOfIntrest=sc.nextDouble();
	double compoundIntrest=principal*(Math.pow(1+rateOfIntrest/100,time))-principal;
	System.out.println("Compound intrest is:"+compoundIntrest);
	sc.close();
	
	
		

	}

}
