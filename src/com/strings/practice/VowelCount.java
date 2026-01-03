package com.strings.practice;

public class VowelCount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String word = "hello world";
		int count =0;
		for(int i=0;i<word.length();i++){
			char ch = word.charAt(i);
			if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' ) {
				count++;
			}
		}
		System.out.println("Number of vowels in the String: "+count);

	}

}
