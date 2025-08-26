package com.nacs.operators;

public class UnaryOperations {
	int no1;

	public UnaryOperations() {

	}

	public UnaryOperations(int no1) {
		this.no1 = no1;
	}

	public int getNo1() {
		return no1;
	}

	public void setNo1(int no1) {
		this.no1 = no1;
	}

	public void preIncrementByOne() {
		++no1;
	}

	public void postIncrementByOne() {
		no1++;
	}

	public void preDecrementByOne() {
		--no1;
	}

	public void postDecrementByOne() {
		no1--;
	}

	public void calculateonceComplement() {
		no1 = ~no1;
	}

}
