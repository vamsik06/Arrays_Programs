package com.strings.practice;

public class CaseConverter {

	public static void main(String[] args) {
		String s = "HeLLo WorLD";
		String res = "";
		for(int i=0;i<s.length();i++) {
			char ch = s.charAt(i);
			if(Character.isLowerCase(ch)) {
				res+=Character.toUpperCase(ch);
			} else if(Character.isUpperCase(ch)){
				res+=Character.toLowerCase(ch);
			}
			else {
				res+=ch;
			}
			
		}
		System.out.println(res);

	}

}
