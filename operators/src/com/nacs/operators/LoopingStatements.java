package com.nacs.operators;

public class LoopingStatements {
	public static void main(String[] a) {
		int table = 5;
		for (int i = 1; i < 11; i++) {
			System.out.println(table + " * " + i + " = " + (table * i));
		}
		int no = 100;
		while (no != 0) {
			no = no / 2;
			System.out.println(no);
		}

	}
}
