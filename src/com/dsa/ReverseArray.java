package com.dsa;

public class ReverseArray {

	public static void main(String[] args) {
		int[] arr = new int[5];
		int left = 0, right = arr.length - 1;
		
		arr[0] = 31;
		arr[1] = 28;
		arr[2] = 12;
		arr[3] = 19;
		arr[4] = 41;
		
		while(left < right) {
			/*
			arr[left] = arr[left] + arr[right];
			arr[right] = arr[left] - arr[right];
			arr[left] = arr[left] - arr[right];
			*/
			
			arr[left] = arr[left] ^ arr[right];
			arr[right] = arr[left] ^ arr[right];
			arr[left] = arr[left] ^ arr[right];
			
			left++;
			right--;
		}
		
		for(int element: arr)
		System.out.println(element);
	}

}
