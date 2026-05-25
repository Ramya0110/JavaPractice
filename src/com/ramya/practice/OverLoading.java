package com.ramya.practice;

public class OverLoading {
	
	public static void main(String[] args) {
		System.out.println(add1(1,0.5f));
		System.out.println(add1(0.5f,2));
	
	}
	
	public static float add1(int a , float b) {
		return a+b;
	}
	
	public static float add1(float a, int b) {
		return a+b;
	}

}
