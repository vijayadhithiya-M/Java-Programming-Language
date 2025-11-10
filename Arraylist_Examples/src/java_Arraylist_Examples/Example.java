package java_Arraylist_Examples;

import java.util.ArrayList;

public class Example {

	public static void main(String[] args) {
		
		ArrayList<Integer> al = new ArrayList<>();
		System.out.println("Array List size - " + al.size());
		al.add(12); // al[0]
		System.out.println("Array Elements are .. " + al);
		System.out.println("Array List size - " + al.size());
		al.add(45); // al[1]
		al.add(32); // al[2]
		al.add(66); // al[3]
		al.add(90); // al[4]
		System.out.println("Array Elements are .. "+ al);
		System.out.println("To Retrive Element .. " + al.get(1));
		System.out.println("To First Element ... " + al.getFirst());
		System.out.println("To Last Element ... " + al.getLast());
		System.out.println("To Remove Element from the List .. " + al.remove(1));
		System.out.println("Array Elements are .. "+ al);
		System.out.println("To Remove First Element .. " + al.removeFirst());
		System.out.println("To Removwe Last Element .. " + al.removeLast());
		System.out.println("Array Elements are .. "+ al);
		al.add(1, 78); // Insert element specified location
		System.out.println("Array Elements are .. "+ al);
		
	}

}
