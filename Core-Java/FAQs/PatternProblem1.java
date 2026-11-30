package com.test;
import java.util.Scanner;
public class PatternProblem1 {
	public static void main(String[] argv) {
		Scanner sc = new Scanner(System.in);
		int num = sc.nextInt();
		int n = num;
		int i =0;
		while(n!=0) {
			i++;
			n-=i;
		}
		int s = 1, s_inc = 0;
		for(int j=1;j<=i;j++) {
			s+=s_inc++;
			int m=s, m_inc=j+1;
			for(int k=j;k<=i;k++) {
				System.out.print(m+" ");
				m+=m_inc++;
			}
			System.out.println();
		}
	}

}
