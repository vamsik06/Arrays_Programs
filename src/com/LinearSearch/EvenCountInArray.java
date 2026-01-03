package com.LinearSearch;

//Input: nums = [12,345,2,6,7896]
//Output: 2

public class EvenCountInArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] nums = {12,345,2,6,7896};

		int res =findNumbers(nums);
		System.out.println(res);
	}
	
	static int findNumbers(int[] nums) {
		int count =0;
		for(int i=0;i<nums.length;i++) {
			if(isEven(nums[i])) {
				count++;
			}
		}
		 return count;
		
	}
	
	static boolean isEven(int num) {
		int counts = count(num);
		return counts%2==0;
	}
	
	static int count(int nums) {
		int count =0;
		while(nums!=0) {
			count++;
			nums/=10;
		}
		return count;
	}
	

}
