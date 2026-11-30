package com.test;

class AAA{
	int i;
}


//class BB{
//	public static void m1(AAA a) {
//		System.out.println(a.i);
//	}
//}

class BB{
	int i;
	public void m1(BB a) {
		System.out.println(i);
		System.out.println(a.i);
	}
}


public class PassingNonPrimitiveArgument {
	public static void main(String[] argv) {
//		AAA a1 = new AAA();
//		a1.i = 10;
//		AAA a2 = new AAA();
//		AAA a3 = new AAA();
//		a2.i = 20;
//		BB.m1(a1);
//		BB.m1(a2);
//		BB.m1(a3);
//		BB.m1(new AAA());
//		BB.m1(null);
		AAA a1 = new AAA();
		a1.i = 10;
		BB b1 = new BB();
		b1.i = 20;
		//b1.m1(a1);
		b1.m1(b1);
		b1.m1(new BB());
	}
}

