package com.practice.strings;

import java.util.Arrays;
import java.util.stream.Collectors;

public class ReverseEachWord {
    public static void main(String[] args) {
        String str = "aditya shashi suke";

//............................using core java............................................
//        String [] str1 = str.split(" ");
//
//        for(int i = str1.length-1; i >= 0; i--) {
//            System.out.println(str1[i]);
//        }

//...........................using stream api.............................................

        String str1 = Arrays.stream(str.split(" ")).map(c -> new StringBuilder(c).reverse().toString())
                .collect(Collectors.joining());

        System.out.println(str1);
    }
}
