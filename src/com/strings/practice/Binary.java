package com.strings.practice;

import java.util.Scanner;

public class Binary {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int num1 = sc.nextInt();
		int num2 = sc.nextInt();
		int n1 = Integer.parseInt(binary(num1));
		int n2 = Integer.parseInt(binary(num2));
		int sum = n1+n2;
		String binary = Integer.toBinaryString(sum);
		System.out.println(binary);
	}
	
	public static String binary(int num) {
		String bi = "";
		while(num!=0) {
			int rem = num %2;
			bi=rem+bi;
			num/=2;
		}
		return bi;
	}

}
