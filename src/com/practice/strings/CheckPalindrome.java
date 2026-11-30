package com.practice.strings;

import java.util.stream.IntStream;

public class CheckPalindrome {
    public static void main(String[] args) {
        String s = "malayalam";
//....................................using core java.....................................
//        String s1 = "";
//        for(int i = s.length()-1; i >=0; i--) {
//            s1 = s1 + s.charAt(i);
//        }
//        if(s1.equals(s)) {
//            System.out.println(s1 +" :palindrome");
//        }
//        else {
//            System.out.println(s1 +" :non palindrome");
//        }

//        boolean s1 = s.equals(new StringBuilder(s).reverse().toString());
//        System.out.println(s1);

//        int left = 0;
//        int right = s.length()-1;
//        boolean isMatch = true;
//
//        while(left < right) {
//            if(s.charAt(left) != s.charAt(right)) {
//                isMatch = false;
//                break;
//            }
//            left++;
//            right--;
//        }
//        System.out.println(isMatch);

//............................................using stream api.......................
//
//        boolean result = IntStream.range(0, s.length())
//                .allMatch(i -> s.charAt(i) == s.charAt(s.length()-1-i));
//
//        System.out.println(result);


    }

}
