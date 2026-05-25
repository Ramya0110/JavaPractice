package com.ramya.practice;

import java.io.IOException;

public class ExceptionPractice {
	
	
	
	public static void main(String[] a) {
		

		
		System.out.println("Statement 1");
//		System.out.println(10/0);
		try {
			example();
		}
		catch(AgeLimitException exp){
			System.out.println(exp);
			System.out.println(exp.getMessage());
			System.err.println(exp.getMessage());
			exp.printStackTrace();
			
		}
		
		finally {
			System.out.println("Finally executed");
		}
//		catch(IOException ioexp) {
//			System.out.println(ioexp);
//		}
		
		System.out.println("Statement 2");
	}
	
	public static void example() throws AgeLimitException  {
//		try {
//			System.out.println(10/0);
//			
//		}
//		catch(ArithmeticException e) {
////			e.printStackTrace();
//			System.out.println(e.getMessage());
//		}
		
		int age = 16;
//		try {
			if(age<18) {
				throw new AgeLimitException("Under Age");
			}
//		}
//		catch(AgeLimitException exp) {
//			System.out.println(exp.getMessage());
//		}
		
		
	}

}

class AgeLimitException extends Exception {
	
	AgeLimitException(String message){
		
		super(message);
	}
}
