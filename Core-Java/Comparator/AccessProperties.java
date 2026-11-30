package com.Comparator;

import java.util.Arrays;
import java.util.Scanner;

public class AccessProperties {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		Mobile[] mobile = null;
		boolean r = true;
		do {
			System.out.println("1. SortBybrand\r\n"
					+ "2. SortByiP\r\n"
					+ "3. SortByrom\r\n"
					+ "4. SortByram\r\n"
					+ "5. SortByprice\r\n"
					+ "6. addMobile\r\n"
					+ "7. display\r\n"
					+ "8. exit");
			System.err.println("Enter Your Choice");
			int choice = scanner.nextInt();
			switch (choice){
			case 1: {
				Arrays.sort(mobile, new SortByMobileBrand());
			}
			break;
			case 2:{
				Arrays.sort(mobile, new SortByiP());
			}
			break;
			case 3:{
				Arrays.sort(mobile, new SortByRomAsc());
			}
			break;
			case 4:{
				Arrays.sort(mobile, new SortByRamAsc());
			}
			break;
			case 5:{
				Arrays.sort(mobile, new SortByPriceAsc());
			}
			break;
			case 6:{
				System.out.println("Enter Number Of Mobile You Enter");
				int num = scanner.nextInt();
				mobile = new Mobile[num];
				for(int i=0;i<num;i++) {
					System.out.println("1. brand\r\n"
							+ "2. iP\r\n"
							+ "3. rom\r\n"
							+ "4. ram\r\n"
							+ "5. price\r\n");					
					mobile[i] = new Mobile(scanner.next(), scanner.next(), scanner.nextInt(), scanner.nextInt(), scanner.nextDouble());
				
				}
			}
			break;
			case 7:{
				for(int i=0;i<mobile.length;i++) {
					System.out.println(mobile[i].toString());
				}
			}
			break;
			case 8:{
				r = false;
				System.out.println("Thank you :) Have a Nice Day");
			}
			break;
			default:
				throw new IllegalArgumentException("Unexpected value: " + choice);
			}
		}while(r);
		scanner.close();
	}	
}
