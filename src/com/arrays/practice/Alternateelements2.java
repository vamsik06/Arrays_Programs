package com.arrays.practice;
import java.util.*;
public class Alternateelements2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[] = {10,20,30,40,50};
		ArrayList<Integer> al = new ArrayList<>();

		for(int i=0;i<arr.length;i++) {
			if(i%2==0) {
				al.add(arr[i]);
			}
		}
		System.out.println(al);
	}

}
