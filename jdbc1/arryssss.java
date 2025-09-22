package jdbc1;

import java.util.Scanner;

public class arryssss {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the array size");
		int size=sc.nextInt();
		int [] arr=new int[size];
		for(int i=0;i<arr.length;i++) {
			System.out.print("enter the age of "+(i+1)+" student");
			arr[i]=sc.nextInt();
		}
		for(int i=0;i<arr.length;i++){
			System.out.print(arr[i]+" ");
		}

	}

}
