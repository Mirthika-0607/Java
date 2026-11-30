package com.Comparable;

public class Emp implements Comparable<Object>{
	String nameString;
	int id;
	int age;
	public Emp(String nameString, int id, int age) {
		this.nameString = nameString;
		this.id = id;
		this.age = age;
	}
	@Override
	public String toString() {
		return "Emp [nameString=" + nameString + ", id=" + id + ", age=" + age + "]";
	}
//	@Override
//	public int compareTo(Object o) {
//		Emp emp = (Emp) o;
//		return this.age-emp.age;
//	}
	@Override
	public int compareTo(Object o) {
		Emp emp = (Emp) o;
		return this.nameString.compareTo(emp.nameString);
	}
	
}
