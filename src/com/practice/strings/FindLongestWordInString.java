package com.practice.strings;

import java.util.Arrays;
import java.util.Comparator;

public class FindLongestWordInString {
    public static void main(String[] args) {
        String s = "aditya shashikant suke  shashikanta";

//................................using core java..........................................
//
//        String longest = "";
//        String [] str = s.split(" ");
//
//        for(String word : str) {
//            if(word.length() > longest.length()) {
//                longest = word;
//            }
//        }
//        System.out.println(longest);

//.................................using stream api......................................

//        String str = Arrays.stream(s.split(" ")).max(Comparator.comparingInt(String :: length)).orElse(" ");
//
//        System.out.println(str);

//        String str = Arrays.stream(s.trim().split("\\s+")).sorted(Comparator.comparingInt(String :: length)).findFirst().orElse(" ");
//        System.out.println(str);

    }

}
