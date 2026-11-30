package com.test;
import java.util.Scanner;
public class Recursion {
	public static void main(String[] argv) {
		Scanner sc = new Scanner(System.in);
		/*int n = sc.nextInt();
		int p = sc.nextInt();
		System.out.println("power: " + power(n,p));
		
		int cnum = sc.nextInt();
		System.out.println("count: " + count(cnum));
		
		int snum = sc.nextInt();
		System.out.println("sum: " + sum(snum));
		
		int rnum = sc.nextInt();
		System.out.println("reverse: " + reverse(rnum));
		
		int pnum = sc.nextInt();
		System.out.println("product: " + product(pnum));
		
		int palindromenum = sc.nextInt();
		System.out.println(palindrome(palindromenum));
		
		int lcm1 = sc.nextInt();
		int lcm2 = sc.nextInt();
		int n = Math.max(lcm1, lcm2);
		System.out.println(lcm(lcm1,lcm2,n));
		
		String str = sc.next();
		System.out.println(rev(str));
		
		String pals = sc.next();
		System.out.println(checkpal(pals));
		
		String vowel = sc.next();
		System.out.println(vowel(vowel,0));
		
		String removeocc = sc.next();
		System.out.println(removeocc(removeocc,0,'a'));
		
		String str = sc.next();
		System.out.println(removeConsecutiveDupilcations(str));
		
		String str = sc.nextLine();
		System.out.println(replace(str));
		
		int[] arr = {1,2,3,4,5,6,7};
		System.out.println(binarySearch(arr,0,arr.length-1,5));
		
		int dnum = sc.nextInt();
		System.out.println(decimalToBinary(dnum));
		
		int gcd1 = sc.nextInt();
		int gcd2 = sc.nextInt();
		System.out.println(gcd(gcd1,gcd2));
		*/
		int num = sc.nextInt();
		System.out.println(countZero(num,0));
	}
	/*
	public static int power(int n, int p) {
		if(p == 1) return n;
		return n* power(n,p-1);
	}
	public static int count(int n) {
		if(n==0) return n;
		return 1+ count(n/10);
	}
	
	public static int sum(int n) {
		if(n==0) return n;
		return n%10+ sum(n/10);
	}
	
	public static int reverse(int n) {
		if(n<9) return n;
		int pow = (int) Math.pow(10,(""+n).length()-1);
		return n%10*pow + reverse(n/10);
	}
	
	public static int product(int n) {
		if(n<9) return n;
		return n%10 * product(n/10);
	}
	
	public static boolean palindrome(int n) {
		if(n < 10) return true;
		int m =(int) Math.pow(10, ((""+n).length()-1));
		if(n/m != n%10) return false;
		n%=m;
		n/=10;
		return palindrome(n);
	}
	
	public static int lcm(int n1, int n2,int n) {
	    if(n%n1==0 && n%n2==0) 
	    	return n;
	    return lcm(n1,n2,n+n);	
	}
	
	public static String rev(String s) {
		int l = s.length();
		if(l==1) return s;
		return s.charAt(l-1)+""+rev(s.substring(0,l-1));
	}
	
	public static boolean checkpal(String s) {
		if(s.length()<2) return true;
		if(s.charAt(0) != s.charAt(s.length()-1)) return false;
		return checkpal(s.substring(1,s.length()-1));
	}
	
	public static int vowel(String s, int c) {
		if(s.length()==0) return c;
		char ch = s.charAt(0);
		if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u')
			c++;
		return vowel(s.substring(1,s.length()),c);
	}
	
	public static String removeocc(String s, int i, char o) {
		if(i==s.length()) {
			return "";
		}
		if(s.charAt(i)==o) 
			return removeocc(s,i+1,o);
		return s.charAt(i)+removeocc(s,i+1,o);
	}
	
	public static String removeConsecutiveDupilcations(String s) {
		if(s.length()<=1) return s;
		if( s.charAt(0) == s.charAt(1)) {
			return removeConsecutiveDupilcations(s.substring(1));
		}
		return s.charAt(0)+ removeConsecutiveDupilcations(s.substring(1));	
	}
	
	public static String replace(String s) {
	    if(s.isEmpty())
	        return "";

	    if(s.charAt(0) == ' ')
	        return '*' + replace(s.substring(1));

	    return s.charAt(0) + replace(s.substring(1));
	}
	
	public static int binarySearch(int[] arr,int f,int l,int t) {
		if(l<f) {
			return -1;
		}
		int mid = (f+l)/2;
		if(arr[mid]==t) return mid+1;
		if(arr[mid]>t) return binarySearch(arr,f,mid-1,t);
		return binarySearch(arr,mid+1,l,t);
	}
	
	public static String decimalToBinary(int n) {
		if(n==1 ) return ""+n;
		return decimalToBinary(n/2) + n%2;
	}
	
	public static int gcd(int a,int b) {
		if(b==0) return a;
		return gcd(b,a%b);
	}
	*/
	public static int countZero(int n, int c) {
		if(n==0) return c;
		String num = ""+n;
		if(num.charAt(num.length()-1) == '0') return countZero(n/10,++c);
		return countZero(n/10,c);
	}
}
