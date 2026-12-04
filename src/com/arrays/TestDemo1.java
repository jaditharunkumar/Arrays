package com.arrays;

public class TestDemo1 {
//1.Print all array elements
	public static void main(String[] args) {
		int [] arr = new int[5];
		arr [0] = 10;
		arr [1] = 20;
		arr [2] = 30;
		arr [3] = 40;
		arr [4] = 50;
		for(int a:arr) {
			System.out.println("All array elements:"+a);
		}
		
		for(int i =0; i<arr.length;i++) {
			System.out.println("All array elements:"+arr[i]);
		}
		
		
//	2.Find the sum of array elements
//	3.Find the average of array elements
		int sum=0;
		double avg=0;
		
		 for(int i=0; i<arr.length;i++) {
			 sum=sum+arr[i];
			 
		 }
		 avg=sum/arr.length;
		 System.out.println("*************************");
		 
		 System.out.println("sum of array:"+sum);
		 System.out.println("average of array:"+avg);
		 
		 int [] a = {10,50, 30, 90, 20};
		 int min=a[0];
		 int max=a[0];
		 
//	4.minimum and maximum elements
		 
//		 for(int i=0; i<a.length;i++) {
//			 if(a[i]<min) {
//				 min=a[i]; 
//			 }else if(a[i]>max) {
//				 max=a[i];
//			 }
//		 }
//		 
		 for(int b:a) {
			 if(b<min) {
				 min=b;
			 }else if(b>max) {
				 max=b;
			 }
		 }
		 System.out.println("*************************");
		 System.out.println("Minimum:"+min);
		 System.out.println("Maximum"+max);
		 
//	5. Count even and odd numbers in an array.
		 
		 int[] c = {10, 15, 20, 25, 30, 35};
		 int count =0;
		 int count1 =0;
		 for(int i=0; i<c.length;i++) {
			 if(c[i] % 2 == 0) {
				 count++;			 
			 }else if(c[i] % 2 != 0) {
				 count1++;		 
			 }
			 
		 }
		 System.out.println("**************************");
		 System.out.println("Even numbers ="+count);
		 System.out.println("Odd numbers = "+count1);	
		 System.out.println("*****Reverse an array*****");
//	6. Reverse an array
		 
		 for(int i = c.length-1;i>=0;i--) {
			 System.out.println(c[i]);
		 }
		 System.out.println("**************************");
		 int [] d =  {10, 20, 30, 40, 50};
		 int search = 60;
		 boolean found=false;
		 for(int i=0; i<d.length;i++) {
			 if(d[i]==search) {
				found = true;
				break;
		 }			 
	}
		 if(found) {
			 System.out.println("Element found");
		 }else {
			 System.out.println("Element not found");
		 }
		 
		 int[] arr1 = {10, 50, 30, 90, 20};
		 
		 int max1=arr1[0];
		 int secondMax = Integer.MIN_VALUE;
		 for(int i=0; i<arr1.length;i++) {
			 if(arr1[i] > max1) {
				 secondMax=max1;
				 max1=arr1[i];	
			 }else if (arr1[i] > secondMax && arr1[i] < max1) {
			        secondMax = arr1[i];
			    }
		 }
		 System.out.println("Largest = " + max1);
		 System.out.println("Second largest = " + secondMax);
		 
	}

}
