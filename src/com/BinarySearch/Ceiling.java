package com.BinarySearch;

public class Ceiling {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = {2,3,5,9,14,16,18};
		int target = 85;
		int res = ceilMethod(arr, target);
		System.out.println(res);
	}

	static int ceilMethod(int[] arr,int target) {
		
		int low =0,high=arr.length-1;
		if(target>arr[high]) {
			return -1;
		}
		while(low<=high) {
			
			int mid = (low+high)/2;
			
			if(arr[mid]==target) {
				return arr[mid];
			} 
			
			else if(arr[mid]<target) {
				low = mid+1;
				
			} 	else {
				high=mid-1;
			}
		}
		return arr[low];
	}
}
