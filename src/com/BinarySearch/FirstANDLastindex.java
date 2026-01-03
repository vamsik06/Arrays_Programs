package com.BinarySearch;

import java.util.Arrays;

public class FirstANDLastindex {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
			int[] nums = {5,7,7,8,8,10};
			int target = 8;
			int[] res = searchRange(nums, target);
			System.out.println(Arrays.toString(res));
		}

		static public int[] searchRange(int[] nums, int target) {
			int[] ans = {-1,-1};
			ans[0] = firstIndex(nums, target);
			ans[1] = LastIndex(nums, target);
			
			return ans;
		}
		static int firstIndex(int[] nums,int target) {
			
			int ans =-1;
			
			int low = 0;int high = nums.length-1;
			while(low<=high) {
				int mid = (low+high)/2;
				if(nums[mid] == target) {
					ans = mid; 
					high=mid-1;
				} else if(nums[mid]<=target) {
					low =mid+1;
				} else {
					high = mid -1;
				}
			}
			return ans;
		}
		
		static int LastIndex(int[] nums,int target) {
			int ans =-1;
			
			int low = 0;int high = nums.length-1;
			while(low<=high) {
				int mid = (low+high)/2;
				if(nums[mid] == target) {
					ans = mid; 
					low=mid+1;
				} else if(nums[mid]<=target) {
					low =mid+1;
				} else {
					high = mid -1;
				}
			}
			return ans;
		}

}
