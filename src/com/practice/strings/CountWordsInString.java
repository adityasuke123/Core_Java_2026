package com.practice.strings;

import java.util.Arrays;

public class CountWordsInString {
    public static void main(String[] args) {
        String str = "aditya sha  shi suke ok";

//..............................using core java.......................................
        int count = 0;

        for(int i = 0; i <= str.length()-1; i++) {
            if(str.charAt(i) != ' ' && (i == 0 || str.charAt(i-1) == ' ')) {
                count++;
            }
        }
        System.out.println(count);

//....................................using stream api...................................

//        long result = Arrays.stream(str.trim().split("\\s+")).count();
//
//        System.out.println(result);
    }
}
