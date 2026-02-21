package com.dsa;

import java.util.Arrays;

public class PairSum {

	public static void main(String[] args) {
	int[] arr = {2,8,5,4,3,0,6,1};
	Arrays.sort(arr);
	int target = 12;
	int left = 0, right = arr.length-1;
	
	while(left < right) {
		int sum = arr[left] + arr[right];
		if(sum == target) {
			System.out.println("{" + arr[left] + ", " + arr[right] + "}");
			left++;
			right--;
		} else if(sum < target) {
			left++;
		} else {
			right--;
		}
	}
	}

}
