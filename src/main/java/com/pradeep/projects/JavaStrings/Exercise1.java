package com.pradeep.projects.JavaStrings;

public class Exercise1 {

	public static void main(String[] args) {

		// String literal
		String s1 = "Java";

		// Another literal with same content (will point to the same object in SCP)
		String s2 = "Java";

		// String created using 'new' keyword (stored in heap)
		String s3 = new String("Java");

		// Comparisons
		System.out.println("s1 == s2 : " + (s1 == s2)); // true - same reference in SCP
		System.out.println("s1 == s3 : " + (s1 == s3)); // false - different object in heap
		System.out.println("s1.equals(s3) : " + s1.equals(s3)); // true - values are same

		// Identity Hash Codes (memory reference simulation)
		System.out.println("\n--- Identity HashCodes ---");
		System.out.println("s1: " + System.identityHashCode(s1));
		System.out.println("s2: " + System.identityHashCode(s2));
		System.out.println("s3: " + System.identityHashCode(s3));

		// Interning example
		String s4 = s3.intern(); // returns reference from SCP
		System.out.println("\nAfter interning:");
		System.out.println("s1 == s4 : " + (s1 == s4)); // true - now both from SCP
	}

}
