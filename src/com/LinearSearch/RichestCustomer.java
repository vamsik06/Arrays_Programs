package com.LinearSearch;

import java.awt.Window.Type;

//Input: accounts = [[1,2,3],[3,2,1]]
//Output: 6
public class RichestCustomer {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[][] accounts = {{1,2,3},{3,2,1}};
		int res =maximumWealth(accounts);
		System.out.println(res);
	}
	
	static int maximumWealth(int[][] accounts) {
		int rich = 0;
        for(int i=0;i<accounts.length;i++) {
        	int sum =0;
        	for(int j=0;j<accounts[i].length;j++) {
        		sum += accounts[i][j];
        	}
        	System.out.println(sum);
        	if(sum>rich) {
        		rich = sum;
        	}
     
    }
		return rich;
}
}
