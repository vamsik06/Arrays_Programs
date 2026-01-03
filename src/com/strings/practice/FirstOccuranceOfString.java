package com.strings.practice;

public class FirstOccuranceOfString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s = "a";
		String sub = "a";
	    int res = occurance(s, sub);
	    System.out.println(res);
		
		
	}
	
	public static int occurance(String s, String sub) {
		for(int i=0;i<=s.length()-sub.length();i++) {
		
			if(s.substring(i,i+sub.length()).equals(sub)) {
				return i;
			}
		}
		return -1;
	}

}
