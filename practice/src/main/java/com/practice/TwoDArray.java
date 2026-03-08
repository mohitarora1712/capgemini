package com.practice;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class TwoDArray {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		List<List<String>> list=new ArrayList<>();
		int n=sc.nextInt();
		sc.nextLine();
		for(int i=0;i<n;i++) {
			String line=sc.nextLine();
			String[] arr=line.split(",");
			List<String> l=new ArrayList<>();
			l.add(arr[0]);
			l.add(arr[1]);
			l.add(arr[2]);
			l.add(arr[3]);
			
			list.add(l);
			
		}
		System.out.println(list);
		
	}
	
	public void extractErrorLogs(List<List<String>> list) {
		
	}
}
