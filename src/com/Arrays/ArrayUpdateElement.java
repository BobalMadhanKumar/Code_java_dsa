package com.Arrays;

import java.util.Arrays;

public class ArrayUpdateElement {

	    
	    public static void main(String[] args) {
	        int[] arr = {1, 3, 5, 7,9,11};
	        int position = 3;
	        int element=88;
	        //creating new array to insert new element
	        int newArr[]=new int [arr.length+1];
	        //insert the values upto postion
	        for (int i=0;i<position;i++) {
	        	newArr[i]=arr[i];
	        }
	        newArr[position]=element;
	        for(int i=position;i<arr.length;i++) {
	        	newArr[i+1]=arr[i];
	        }
	        System.out.println("old array:"+Arrays.toString(arr));
	        System.out.println("new array:"+Arrays.toString(newArr));
	        
	        	    }
	}

		

