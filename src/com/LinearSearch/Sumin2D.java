package com.LinearSearch;

public class Sumin2D {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[][] arr= {{1,2,3},{1,2,3},{1,2,3}};
		sum(arr); 
		
	}
	static void sum(int[][] arr) {
		
		for(int i=0;i<arr.length;i++) {
			int sum =0;
			
			for(int j=0;j<arr[i].length;j++) {
				sum +=arr[i][j];
			}
			System.out.println(sum);
		}
		
	}
}
