package com.strings.practice;

public class FrequencyOfEachCharacter {

	public static void main(String[] args) {
		String s = "aabbcc";
		int[] store = new int[256];
		for(int i=0;i<s.length();i++) {
			char ch = s.charAt(i);
			store[ch]++;
		}
		for(int i=0;i<store.length;i++) {
			if(store[i]>0) {
				System.out.println((char)(i)+" : "+store[i]);
			}
		}
	}
}
