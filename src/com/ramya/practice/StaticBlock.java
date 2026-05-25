package com.ramya.practice;

public class StaticBlock {
	static {
		System.out.println("First Block");
	}
	public static void main(String[] args) {
		System.out.println(Example.i);
	}


}

class Example{
	
	static int i;
	
	static {
		i = 15;
		System.out.println("Static Block");
	}
}