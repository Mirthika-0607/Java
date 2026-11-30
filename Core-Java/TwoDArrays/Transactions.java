package com.TwoDArrays;

import java.util.Scanner;

public class Transactions {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		int n = 2;
		String[][] tr = new String[4][4];
		for(int i=0;i<n;i++) {
			for(int j=0;j<4;j++) {
				tr[i][j] = scanner.next();
			}
		}
		for(int i=0;i<n;i++) {
			for(int j=i+1;j<n;j++) {
				int count = 0;
				for(int k=0;k<2;k++) {
					if(tr[i][k].equals(tr[j][k])) {
						count++;
					}
				}
				if(count ==2) {
					System.out.println("error duplication transaction");
					return;
				}
				if((Integer.parseInt(tr[i][2])-Integer.parseInt(tr[j][2]))>60) {
					System.out.println("Fraud detection");
					return;
				}
			}
		}
		for(int i=0;i<n-1;i++) {
			if(Math.abs(Integer.parseInt(tr[i][2])-Integer.parseInt(tr[i+1][2]))>60) {
				System.out.println("Fraud detection");
				return;
			}
		}
		System.out.println("All transactions are valid");
	}
}
