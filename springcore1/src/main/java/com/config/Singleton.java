package com.config;

//public class Main {
//
//    public static void main(String[] args) {
//
//        Singleton s1 = Singleton.getS();
//        Singleton s2 = Singleton.getS();
//
//        System.out.println(s1 == s2); // true
//    }
//}
public class Singleton {

    // Step 1 : private static object reference
    private static Singleton s;

    // Step 2 : private constructor
    private Singleton() {
        System.out.println("Object Created");
    }

    // Step 3 : public method to access object
    public static Singleton getS() {

        if(s == null) {
            s = new Singleton();
        }

        return s;
    }
}
