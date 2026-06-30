package com.Arrays;

import java.util.Arrays;

public class updateElement {
	public static void updateElement(int []arr,int size,int position,int newVal) {
		if (position<0||position>=size) {
			System.out.println("Invalid positon");
		}
		else
		{
			arr[position]=newVal;
			System.out.println("updated data:"+position+" "+newVal);
		}
	}
	public static void main(String[] args) {
		int [] arr= {2,3,4,5,6,7};
		updateElement.updateElement(arr, arr.length,3,77);
		System.out.println(Arrays.toString(arr));
	}

}
