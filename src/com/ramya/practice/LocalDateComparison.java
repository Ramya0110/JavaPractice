package com.ramya.practice;

import java.time.LocalDate;

public class LocalDateComparison {
	
	public static void main(String[] args) {
		LocalDate.of(2009,11,10);
		LocalDate.of(2009,10,8);
		long daysBetweenS1 = java.time.temporal.ChronoUnit.DAYS.between(LocalDate.of(2024,11,10), LocalDate.now());
		long daysBetweenS2 = java.time.temporal.ChronoUnit.DAYS.between(LocalDate.of(2024,10,8), LocalDate.now());
		Long difference = daysBetweenS2-daysBetweenS1;
		System.out.println(daysBetweenS1);
		System.out.println(daysBetweenS2);
		System.out.println(difference);
	}

}
