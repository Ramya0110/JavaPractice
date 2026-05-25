package com.ramya.practice;

import java.io.IOException;

public class Casting {
	
	public static void main(String[] a) {
		Dog tommy = new Dog();
		tommy.setName("Tommy");
		tommy.setColour("Brown");
//		tommy.setBreed("German Shepard");
		tommy.setGender("M");
		tommy.setAge(7);
		
	}

}

class Animal {

	private String name;
	private String colour;
	private String gender;
	private int age;
	
	Animal(){
		System.out.println("Animal Constructor");
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getColour() {
		return colour;
	}

	public void setColour(String colour) {
		this.colour = colour;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

}

class Dog extends Animal {
	
	Dog(){
		System.out.println("Dog Constructor");
	}

	private String breed;
	

	public String getBreed() throws IOException{
		return breed;
	}

	public void setBreed(String breed) {
		this.breed = breed;
	}
	


}