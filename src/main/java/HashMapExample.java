package main.java;

import java.util.HashMap;

public class HashMapExample {

	public static void main(String[] args) {
		
		HashMap<Integer,String> hm = new HashMap<Integer,String>();
		
		hm.put(1,"Vineet");
		hm.put(2, "Java");
		hm.put(4, "Apple");
		hm.put(3, "Vineet");
		hm.put(4, "cake");
		hm.put(5, "Apple");
		hm.put(6, "mango");
		hm.put(7, "cherry");
		
		System.out.println(hm);
		System.out.println(hm.get(3));
		
	}

}
