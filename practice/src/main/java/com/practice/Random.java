package com.practice;

import java.util.*;

public class Random
{
    public static String validateEmail(String email)     
    {    
        String regex = "^[a-z]{3,}\\.[a-z]{3,}\\d{4,}@(hr|it|finance|admin)\\.company\\.com$";
        
        if(email.matches(regex))
            return "VALID";
        else
            return "INVALID";
    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        
        int N = sc.nextInt();
        sc.nextLine();
        
        for(int i = 0; i < N; i++)
        {
            String email = sc.nextLine();
            System.out.println(validateEmail(email));
        }
        
        sc.close();
    }
}