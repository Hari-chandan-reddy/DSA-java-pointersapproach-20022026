package com.dsa;

public class MergeTwoArrays {

	public static void main(String[] args) {
		int[] arr1 = {10, 30, 50, 70, 90};
		int[] arr2 = {20, 40, 60, 80, 100};
		
		int[] mergedArray = new int[(arr1.length + arr2.length)];
		
		int i = 0, j = 0, k = 0;

        while(i < arr1.length && j < arr2.length) {
            if (arr1[i] <= arr2[j]) {
                mergedArray[k++] = arr1[i++];
            } else {
                mergedArray[k++] = arr2[j++];
            }
        }
        
        while(i < arr1.length) {
        	mergedArray[k++] = arr1[i++];
		}
        
        while(j < arr2.length) {
        	mergedArray[k++] = arr2[j++];
        }
		
		for(int value: mergedArray) {
			System.out.println(value);
		}	
	}
}
