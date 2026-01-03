package com.strings.practice;

import java.util.Scanner;

public class Prg1 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
        // TODO: Ask user for two input strings
        // TODO: Compare the strings and print the result
        String s1 = scanner.next();
        String s2 = scanner.next();
        if(s1.equalsIgnoreCase(s2)) {
            System.out.println("The strings are equal.");
        } else{
            System.out.println("The strings are not equal.");
        }
        scanner.close();
	}

}
