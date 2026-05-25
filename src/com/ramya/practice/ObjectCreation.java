package com.ramya.practice;

import java.util.Collection;
import java.util.Collections;
import java.util.LinkedList;

//create an interface and create a method in it.Implement that method in a class

interface InterfaceExample {
	void getName();
}

interface Interface2{
	
}

class SampleClass implements InterfaceExample,Interface2{
	@Override
	public void getName() {
		// TODO Auto-generated method stub
		
	}
	
}

public class ObjectCreation {
	
	public static void main(String[] args) {
		SampleClass s = new SampleClass();
		s.getName();
		
//		InterfaceExample i = new InterfaceExample();
		
         int[] a = new int[10];
         a[0] = 5;
         a[1] = 10;
         int[] b = {5,6,7,8,9};
         Object[] o = new Object[4];
         o[0] = new ObjectCreation();
         o[1] = b;
         o[2] = a;
         ObjectCreation obj = new ObjectCreation();
         obj.add(new int[] {1,2,3,4});
	}
	
	public int add(int[] arr) {
		return arr.length;
	}
	
	
	
	

}


