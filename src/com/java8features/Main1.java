package com.java8features;

import java.util.function.Predicate;

public class Main1 {
	public static void main(String[] args) {
		Predicate<String> p=s->s.startsWith("A");
		String name="Arikrishna ";
		if(p.test(name)) {
			System.out.println("string start with A");
			
		}
		else {
			System.out.println("String doesnot starting with A");
		}
	}

}
