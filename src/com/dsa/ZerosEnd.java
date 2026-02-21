package com.dsa;

import java.util.Arrays;

public class ZerosEnd {

	public static void main(String[] args) {
		int[] arr = {3,0,11,1,0,9,0,15,0};
		int left = 0, right = 0;
		
		while(right < arr.length) {
			if(arr[right] != 0) {
			    if(left != right) {
			        int temp = arr[left];
			        arr[left] = arr[right];
			        arr[right] = temp;
			    }
			    left++;
			}
			right++;
		}
		
		Arrays.sort(arr, 0, left);
		
		for(int element: arr) {
			System.out.println(element);
		}	
	}
}
