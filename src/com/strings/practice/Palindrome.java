package com.strings.practice;

public class Palindrome {

	public static void main(String[] args) {
		String s = "madam";
		String rev = new StringBuilder(s).reverse().toString();
//		for(int i= s.length()-1;i>=0;i--) {
//			rev+=s.charAt(i);
//		}
		
		if(s.equals(rev)) {
			System.out.println("Yes it is a palindrome.");
		} else {
			System.out.println("No it is not a palindrome");
		}
//		
	}

}
