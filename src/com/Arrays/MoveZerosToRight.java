package com.Arrays;

import java.util.Arrays;

public class MoveZerosToRight {
	public static void main(String[] args) {
		int []arr= {1,2,0,4,5,0,8,0,9};
		int []newArr=new int [arr.length];
		int j =0;
		for (int i=0;i<arr.length;i++) {
			if(arr[i]==0) {
				
				continue;
			}
			newArr[j]=arr[i];
			j++;
					}
		System.out.println(Arrays.toString(newArr));

	}

}
