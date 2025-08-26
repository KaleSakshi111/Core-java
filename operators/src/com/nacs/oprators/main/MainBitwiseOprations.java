package com.nacs.oprators.main;

import com.nacs.operators.BinarryOperations;
import com.nacs.operators.UnaryOperations;
import com.nacs.operators.BitwiseShiftOperation;

public class MainBitwiseOprations {
	public static void main(String[] args) {
		BinarryOperations addition = new BinarryOperations();
		addition.setNo1(10);
		addition.setNo2(20);
		int addResult = addition.addOfNo1andNo2();
		System.out
				.println("Addition result for " + addition.getNo1() + " and " + addition.getNo2() + " = " + addResult);

		BinarryOperations substraction = new BinarryOperations();
		substraction.setNo1(10);
		substraction.setNo2(addResult);
		int subResult = substraction.subOfNo1andNo2();
		System.out.println("Substraction result for " + substraction.getNo1() + " and " + substraction.getNo2() + " = "
				+ subResult);

		BinarryOperations multiplication = new BinarryOperations();
		multiplication.setNo1(10);
		multiplication.setNo2(subResult);
		int multiResult = multiplication.multiOfNo1andNo2();
		System.out.println("Multiplication result for " + multiplication.getNo1() + " and " + multiplication.getNo2()
				+ " = " + multiResult);

		BinarryOperations division = new BinarryOperations();
		division.setNo1(10);
		division.setNo2(multiResult);
		int divResult = division.divOfNo1andNo2();
		System.out.println("Division result for " + multiplication.getNo1() + " and " + multiplication.getNo2() + " = "
				+ divResult);

		BinarryOperations module = new BinarryOperations();
		module.setNo1(10);
		module.setNo2(addResult);
		int moduleResult = module.moduleOfNo1andNo2();
		System.out.println("Module result for " + module.getNo1() + " and " + module.getNo2() + " = " + moduleResult);

		// Unary Operations
		UnaryOperations unaryOperations = new UnaryOperations();
		unaryOperations.postIncrementByOne();
		int temp = unaryOperations.getNo1();
		System.out.println("Pst Increment : " + temp);

		unaryOperations.preIncrementByOne();
		int temp0 = unaryOperations.getNo1();
		System.out.println("Pre Increment : " + temp0);

		unaryOperations.postDecrementByOne();
		int temp1 = unaryOperations.getNo1();
		System.out.println("Post Decrement : " + temp1);

		unaryOperations.preIncrementByOne();
		int temp2 = unaryOperations.getNo1();
		System.out.println("Pre Decrement : " + temp2);

		BitwiseShiftOperation shiftOperation = new BitwiseShiftOperation(-100);
		System.out.println(shiftOperation.leftShiftWithPosition(1));
		System.out.println(shiftOperation.rightShiftWithPosition(1));
		System.out.println(shiftOperation.unsignedRightShiftWithPositin(1));

	}

}
