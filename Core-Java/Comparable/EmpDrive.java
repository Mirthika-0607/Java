package com.Comparable;

import java.util.Arrays;

public class EmpDrive {
	public static void main(String[] args) {
		 Emp e1 = new Emp("Mirthika", 1, 21);
		 Emp e2 = new Emp("Balamurugan", 2, 51);
		 Emp e3 = new Emp("YogaDharshini", 3, 42);
		 Emp e4 = new Emp("Harivignesh", 4, 19);
		 Emp e5 = new Emp("Dhanalakshimi", 5, 60);
		 Emp e6 = new Emp("Shivagami", 6, 79);
		 Emp[] emps = {e1,e2,e3,e4,e5,e6};
		 Arrays.sort(emps);
		 for(Emp emp:emps) {
			 System.out.println(emp);
		 }
	}
}
