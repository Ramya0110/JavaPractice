package com.ramya.practice;

import java.util.ArrayList;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Collectors;

public class FunnctionlInterfaceExample {
	public static void main(String[] args) {
		
		ArrayList<Integer> numbers = new ArrayList<Integer>();
		numbers.add(1);
		numbers.add(2);
		numbers.add(3);
		
		Consumer<Integer> consumer = (item)-> {

			System.out.println(item+5);
		};
		numbers.forEach(consumer);
		
		
		Predicate<Integer> checkForEven =(num)->{
			return num%2==0;
		};
	    numbers.removeIf(checkForEven);
	    System.out.println(numbers);
	    
		
		Function<Integer,Integer> addFunction= (item)->{
			
			item=item+5;
			return item;
		};		
		System.out.println(numbers.stream().map(addFunction).collect(Collectors.toList()));
		
		Supplier<Integer> output=()-> {
			return 0;
		};
		numbers.stream().findFirst().orElseGet(output);
	}
	

}
