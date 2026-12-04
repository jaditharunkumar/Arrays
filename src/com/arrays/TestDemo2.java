package com.arrays;

public class TestDemo2 {

	public static void main(String[] args) {
		int [] arr = {1,1,0,1,1,1};
		
		int count = 0;
		int max = 0;
		
		int startedindex=-1;
		int endingindex=-1;
		
		int currentindex=0;
		
		for(int i=0; i<arr.length;i++) {
			if(arr[i]==1) {
				count++;
				currentindex=arr[i];
				if(count>max) {
					max=count;
					startedindex=currentindex;
					endingindex=arr[i];
				}
			}else {
				count=0;
			}
		}
		System.out.println("Maximum consective = "+ max);
		System.out.println("startedindex = "+ startedindex);
		System.out.println("endingindex = "+ endingindex);

	}

}
