package com.Comparator;

import java.util.Arrays;

public class MobileDriver {
	public static void main(String[] args) {
		Mobile m1 = new Mobile("Samsung", "12A001", 4, 128, 20000);
		Mobile m2 = new Mobile("Redmi", "13B001", 8, 256, 30000);
		Mobile m3 = new Mobile("Oppo", "14CD001",16, 256, 20000);
		Mobile m4 = new Mobile("Nothing", "12A0019", 8, 64, 40000);
		Mobile m5 = new Mobile("Google", "12A0111", 4, 128, 50000);
		Mobile[] mobiles = {m1,m2,m3,m4,m5};
		
		Arrays.sort(mobiles,new SortByMobileBrand());
		for(Mobile m:mobiles) {
			System.out.println(m);
		}
		System.out.println("======================");
		
		Arrays.sort(mobiles,new SortByiP());
		for(Mobile m:mobiles) {
			System.out.println(m);
		}
		System.out.println("======================");
		
		Arrays.sort(mobiles,new SortByPriceAsc());
		for(Mobile m:mobiles) {
			System.out.println(m);
		}
		System.out.println("======================");
		
		Arrays.sort(mobiles,new SortByPriceDsc());
		for(Mobile m:mobiles) {
			System.out.println(m);
		}
		System.out.println("======================");
		
		Arrays.sort(mobiles,new SortByRamAsc());
		for(Mobile m:mobiles) {
			System.out.println(m);
		}
		System.out.println("======================");
		
		Arrays.sort(mobiles,new SortByRamDsc());
		for(Mobile m:mobiles) {
			System.out.println(m);
		}
		System.out.println("======================");
		
		Arrays.sort(mobiles,new SortByRomAsc());
		for(Mobile m:mobiles) {
			System.out.println(m);
		}
		System.out.println("======================");
		
		Arrays.sort(mobiles,new SortByRomDsc());
		for(Mobile m:mobiles) {
			System.out.println(m);
		}
		System.out.println("======================");
	}
}
