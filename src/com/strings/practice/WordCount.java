package com.strings.practice;

public class WordCount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s = "Java is fun to learn";
		String[] words = s.split(" ");
		int count =0;
		for(String st:words) {
			count++;
		}
		System.out.println(count);
		
		
		

	}

}
