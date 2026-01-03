package com.strings.practice;

public class ReplaceVowels {

	public static void main(String[] args) {
		String s = "programming";
		String newStr="";
		for(int i=0;i<s.length();i++) {
			char ch = s.charAt(i);
			if(ch =='a' || ch =='e' || ch =='i' || ch =='o' || ch =='u') {
				ch = '*';
				newStr+=ch;
			} else {
				newStr+=ch;
			}
		}
		System.out.println(newStr);

	}

}
