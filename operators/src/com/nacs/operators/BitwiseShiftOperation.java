package com.nacs.operators;

public class BitwiseShiftOperation {
	int no1;
	
	public BitwiseShiftOperation() {
		
	}
	
	public BitwiseShiftOperation(int no1) {
		this.no1 = no1;	
	}
	
	public int getNo1() {
		return no1;
	}
	
	public void setNo1(int no1) {
		this.no1 = no1;
	}
	
	public int leftShiftWithPosition(int position) {
		return no1 << position;
	}
	
	public int rightShiftWithPosition(int position) {
		return no1 >> position;
	}
	
	public int unsignedRightShiftWithPositin(int position) {
		return no1 >>> position;
	}
}
