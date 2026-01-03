package com.strings.practice;

public class LengthOfLastWord {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s  = "    fly me   to   the moon  ";
		
		lastLength(s);
	}

	public static void lastLength(String s) {
		String[] str = s.trim().split("\\s+");
		String lastWord = str[str.length-1];
		System.out.println(lastWord.length());	
	}
}


