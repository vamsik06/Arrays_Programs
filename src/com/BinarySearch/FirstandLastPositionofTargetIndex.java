package com.BinarySearch;
import java.util.*;

public class FirstandLastPositionofTargetIndex {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] nums = {5,7,7,8,8,10};
		int target = 85;
		int[] res = searchRange(nums, target);
		System.out.println(Arrays.toString(res));
	}

	static public int[] searchRange(int[] nums, int target) {
		
		int[] res = {-1,-1};
		for(int i=0;i<nums.length;i++){
		    if(nums[i]==target){
		        if(res[0]==-1){
		            res[0] = i;
		        }
		        res[1] =i;
		    }
		}
        return  res;
    }
}
