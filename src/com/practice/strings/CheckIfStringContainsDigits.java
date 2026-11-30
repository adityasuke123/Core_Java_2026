package com.practice.strings;

import java.util.stream.IntStream;

public class CheckIfStringContainsDigits {
    public static void main(String[] args) {
        String str = "aditya suke";

//.....................................using core java.......................................
//        boolean isDigit = true;
//
//        for(int i = 0; i <= str.length()-1; i++) {
//            char ch = str.charAt(i);
//            if(!Character.isDigit(ch)) {
//                isDigit = false;
//                break;
//            }
//        }
//        System.out.println(isDigit);

//...................................using stream api........................................

//        boolean digit = str.chars().allMatch(Character :: isDigit);
//        System.out.println(digit);

        boolean digit = IntStream.range(0, str.length())
                .allMatch(i -> Character.isDigit(str.charAt(i)));

        System.out.println(digit);
    }
}
