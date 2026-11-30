package com.This;
class t1{
	int i=0;
	public void m1(int j) {
		int i=0;
		this.i = j;
		System.out.println(i);
		System.out.println(this.i);
	}
}
public class ThisKeyword {
	public static void main(String[] args) {
		t1 t = new t1();
		t.m1(10);
	}
}
