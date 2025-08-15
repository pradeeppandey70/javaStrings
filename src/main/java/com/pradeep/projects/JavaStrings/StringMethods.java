package com.pradeep.projects.JavaStrings;

public class StringMethods {

	public static void main(String[] args) {
		String name = "Selenium Automation";
		System.out.println(name.length());
		
		String gpt = "OpenAI ChatGPT";
		System.out.println(gpt.charAt(0));
		System.out.println(gpt.charAt(13));
		
		String text = "Java Automation Testing";
		System.out.println(text.substring(5,15));
		
		String s1 = "Selenium";
		String s2 = "selenium";
		System.out.println(s1.equals(s2));
		System.out.println(s1.equalsIgnoreCase(s2));
		
		//lexicographical like dictionary order comparison
		System.out.println("pradeep".compareTo("praeedp"));
		System.out.println("pradeep".compareTo("pradeep"));
		System.out.println("praeedp".compareTo("pradeep"));
		
		String str1 = "hello";
		System.out.println(str1.toUpperCase());
		
		String str2 = "HELLO";
		System.out.println(str2.toLowerCase());
		
		String str3 = "   hello   ";
		System.out.println(str3.trim());
		
		String str4 = "Pradeep";
		System.out.println(str4.contains("deep"));
		
		
		

	}

}
