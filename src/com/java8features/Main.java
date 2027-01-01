package com.java8features;

import java.util.function.Predicate;

public class Main {

	public static void main(String[] args) {
		Predicate <Integer> p=n->n%2==0;
		int num=13;
		if(p.test(num)) {
			System.out.println("even number");
			
			
		}
		else {
			System.out.println("odd number");
		}
	}

}
