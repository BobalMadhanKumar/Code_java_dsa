package com.Arrays;

import java.util.Arrays;

public class DeleteElement {
	public static void main(String[] args) {
		int [] arr= {3,4,5,6,7,9};
		int position=3;
		int []newArr=new int[arr.length-1];
		int j=0;
		for(int i=0;i<arr.length;i++)
		{
			if(i==position) {
				continue;
			}
			newArr[j]=arr[i];
			j++;
		}
		System.out.println(Arrays.toString(newArr));
	}

}
