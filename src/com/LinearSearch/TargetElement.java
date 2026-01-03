package com.LinearSearch;

public class TargetElement {

	public static void main(String[] args) {
		
		int[] arr = {10,20,30,40,50,60,70};
		int target = 60;
		int res = Target(arr,target);
		System.out.println(res);
	}
	
	static int Target(int[] arr,int target) {
		if(target ==0) {
			return -1;
		}
		for(int i=0;i<arr.length;i++) {
			if(arr[i] == target) {
				return i;
			}
		}
		
		return -1;
	}
}
