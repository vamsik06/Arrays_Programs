package com.LinearSearch;

public class MaxIn2D {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[][] arr = {
				{10,20,30,4},
				{65,85,45,69},
				{94,58,69,21}
		};
		
		int res = method(arr);
		System.out.println(res);
	}
	
	static int method(int[][] arr) {
		int max = arr[0][0];
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr[i].length;j++) {
				if(arr[i][j] > max) {
					max = arr[i][j];
					
				}
			}
		}
		return max;
	}

}
