package com.codegnan.fundamentals;
import java.util.Scanner;
public class StudentGrade {

	public static void main(String[] args) {
		 Scanner sc=new Scanner(System.in);
		 System.out.println("Enter the marks:");
		 double marks=sc.nextDouble();
		 String grade=marks>100?"marks not valid":(marks>=90)?"o":(marks>=80)?"s":(marks>=70)?"a":(marks>=60)?"b":(marks>=50)?"c":(marks>=40)?"d":"F";
System.out.println(grade);
sc.close();
	}

}
  