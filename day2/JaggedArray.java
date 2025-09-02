package com.ethnus.day2;

public class JaggedArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[][] = new int[3][];
		arr[0]= new int[3];
		//intg[ myArray={12},[32,12,38},(14,6),(3}};
		arr[1]= new int[4];
		arr[2]= new int[2];
		int count = 0;
		for (int i = 0; i < arr.length; i++)
		for(int j = 0; j< arr[i].length; j++)
		arr[i][j] = count++;
		for (int i = 0; i< arr.length; i++){
		for (int j= 0; j< arr[i].length; j++){
		//Jagged Array
		System.out.print(arr[i][j]+" ");
		}
		System.out.println();
		}

	}

}
