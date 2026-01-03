package com.arrays.practice;

public class Alternateelements {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[] = {10,20,30,40,50}; // 10,30,50
		int newArr[] = new int[arr.length];
		
		for(int i=0;i<arr.length;i++) {
			if(i%2==0) {
				newArr[i] = arr[i];
			}
		}
		
		for(int i=0;i<newArr.length;i++) {
			if(newArr[i] !=0) {
			System.out.println(newArr[i]);
			}
		}

	}

}
