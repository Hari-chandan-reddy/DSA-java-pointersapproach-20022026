package com.dsa;

public class Palindrome2P {

	public static void main(String[] args) {
		String string = "madama";
		boolean check = true;
		
		char[] letter = string.toCharArray();
		int left = 0, right = letter.length - 1;
		
		while(left < right) {
			if(letter[left] != letter[right]) {
				check = false;
			} else {
				left++;
				right--;
			}
		}
		
		if(check) {
			System.out.println("Is palindrome.");
		} else {
			System.out.println("Is not palindrome.");
		}
	}
}
