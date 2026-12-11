package com.collections;

import java.util.Collection;
import java.util.ArrayList;

public class Collections1 {

	public static void main(String[] args) {

		// Collection is a raw type.
		// References to generic type Collection<E> should be parameterized
		Collection<String> c1 = new ArrayList<>();

		c1.add("Srikanth");
		c1.add("Java");
		c1.add("Vcube");
		c1.add(null);
		c1.add(null);
		c1.add(null);

		System.out.println(c1);
	}

}