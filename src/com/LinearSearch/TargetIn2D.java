package com.LinearSearch;

public class TargetIn2D {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[][] arr = {
				{10,20,30,4},
				{65,85,45,69},
				{94,58,69,21}
		};
		
		int target = 65;
		int res[] = method(arr,target);
		System.out.println(res[0]+" : "+res[1]);
		

	}
	
	static int[] method(int[][] arr,int target) {
		
		for(int i=0;i<arr.length;i++){
			for(int j=0;j<arr[i].length;j++) {
				if(arr[i][j] == target) {
					return new int[]{i, j};
				}
			}
		}
		return new int[]{-1,-1};
	}
}
