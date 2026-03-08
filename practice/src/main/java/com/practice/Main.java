package com.practice;

import java.util.*;
import java.util.Scanner;

public class Main{

public static void main(String[] args){

Scanner sc=new Scanner(System.in);

int n=sc.nextInt();
sc.nextLine();

StockTracker obj=new StockTracker();

for(int i=0;i<n;i++){

String input=sc.nextLine();

String arr[]=input.split(" ");

String command=arr[0];


if(command.equals("addStockPrice")){

}

else if(command.equals("removeStock")){

}

else if(command.equals("getStockTrend")){

}

else if(command.equals("getHighestPrice")){

}

}

}
}

class StockTracker{

Map<String , List<Double>> map;


// addStockPrice
public void addStockPrice(String stock , double price){

    // if stock not present create list

    // add price
}



// removeStock
public void removeStock(String stock){

    // remove from map
}



// getStockTrend
public String getStockTrend(String stock){

    // if stock not exist
        // return "No data"

    // get list

    // if size ==1 → Stable

    // boolean increasing
    // boolean decreasing
    // boolean stable

    // loop compare current and previous price

    // decide trend

}



// getHighestPrice
public String getHighestPrice(String stock){

    // if not exist
        // No data

    // find max price

    // format two decimal

}

}
