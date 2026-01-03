package com.strings.practice;

public class FirstNonRepeatingChar {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s = "sswis";
		int[] freq = new int[256];
		for(int i=0;i<s.length();i++) {
			char ch = s.charAt(i);
			freq[ch]++;
		}
		
		for(int i=0;i<s.length();i++) {
			if(freq[s.charAt(i)]==1) {
				System.out.println(s.charAt(i));
				return;
				
			}
			
		}

	}

}
