package com.java8features;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Main5 {
	public static void main(String[] args) {
		List<Integer> number = Arrays.asList(1, 2, 3, 4, 5);
		List<Integer> sn=number.stream().map(n->n*n).collect(Collectors.toList());
		System.out.println(sn);

	}

}
