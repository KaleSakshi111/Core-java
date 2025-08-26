package com.nacs.operators;

public class BinarryOperations {
	int no1 = 20;
	int no2 = 30;
	public BinarryOperations() {
		
	}
	public BinarryOperations(int no1, int no2) {
		this.no1 = no1;
		this.no2 = no2;
	}

	public int getNo1() {
		return no1;
	}
	
	public int getNo2() {
		return no2;
	}
	
	public void setNo1(int no1) {
		this.no1 = no1;
	}
	
	public void setNo2(int no2) {
		this.no2 = no2;
	}
	
	public int addOfNo1andNo2() {
		int result = no1 + no2;
		return result;
	}
	
	public int subOfNo1andNo2() {
		return  no2 - no1;
	}
	
	public int multiOfNo1andNo2() {
		return no1 * no2;
	}
	
	public int divOfNo1andNo2() {
		return no1/no2;
	}
	
	public int moduleOfNo1andNo2() {
		return no1%no2;
	}
	
	public int bitwiseAndOnTwoNos() {
		return no1&no2;
	}
	
	public int bitwiseOrOnTwoNos() {
		return no1|no2;
	}
	
	public int bitwiseXOROnTwoNos() {
		return no1^no2;
	}
	
	
}
