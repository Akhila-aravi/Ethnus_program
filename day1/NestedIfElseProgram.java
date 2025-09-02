package com.ethnus.day1;

public class NestedIfElseProgram {

	public static void main(String[] args) {
		int a =10;
		if(a<12) {
			if(a>5) {
				System.out.println("Inner if block executed");
			}
			else {
				System.out.println("Inner else block is executed");
			}
		}
		else {
			System.out.println("Outer else block is executed");
		}
		
	}

}
