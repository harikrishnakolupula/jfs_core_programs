package com.java8features;

import java.util.function.Function;

public class Main3 {
	public static void main(String[] args) {
		Function<Integer,Integer> cube=n->n*n*n;
		int result=cube.apply(5);
		System.out.println("cube of a number "+result);
	}

}
