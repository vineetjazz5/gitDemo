package main.java;

import java.util.*;

public class HashSetExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		HashSet<String> a = new HashSet<String>();

		a.add("apple");
		a.add("cake");
		a.add("sum");
		a.add("apple");
		a.add("aaple");
		a.add("banana");
		a.add("cherry");
		a.add("mango");
		a.add("apple");
		System.out.println(a);

		Iterator<String> i = a.iterator();
		while (i.hasNext()) {

			System.out.println(i.next());
		}
	}

}
