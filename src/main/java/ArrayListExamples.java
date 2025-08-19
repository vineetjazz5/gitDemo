package main.java;

//import java.util.ArrayList;
import java.util.*;

public class ArrayListExamples {

	public static void main(String[] args) {
	
		ArrayList<String> list =new ArrayList<String>();
		list.add("Vineet");
		list.add("Prasad");
		list.add("Java");
		
		System.out.println(list);
		list.add(2,"learning");
		System.out.println(list);
		
		/*list.remove(1);
		System.out.println(list);*/
		
		String aa=list.get(2);
		System.out.println(aa);
		
		boolean qa = list.contains("Vineet");
		
		System.out.println(qa);
		
		System.out.println(list.indexOf("Java"));
		int len = list.size();
		System.out.println(len);
		
ArrayList<String> a = new ArrayList<String>();
        
        a.add("aaple");
        a.add("banana");
        a.add("cherry");
        a.add("mango");
        a.add("apple");
        System.out.println(a);
	}

}
