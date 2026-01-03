package com.strings.practice;

public class RemoveAllSpaces {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s = "Code plus hub";
		String newStr = "";
		for(int i=0;i<s.length();i++) {
			char ch = s.charAt(i);
			if(ch !=' ') {
				newStr+=ch;
			}
		}
		System.out.println(newStr);

	}

}
