package com.LinearSearch;

public class CharSearch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s = "Vamsi";
		char ch = 'd';
		boolean res = search(s, ch);
		System.out.println(res);

	}
	static boolean search(String s,char ch) {
	
		
		for(int i=0;i<s.length();i++) {
			char c= s.charAt(i);
			if(ch ==c) {
				return true;
			}
		}
		return false;
	}
	

}
