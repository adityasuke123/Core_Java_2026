package com.practice.strings;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class ReverseStrings {
    public static void main(String[] args) {
        String s = "aditya shashi suke";
//.....................................using core java...............................
//        String s1 = "";
//
//        for(int i = s.length()-1; i >= 0; i--) {
//            s1 = s1 + s.charAt(i);
//        }
//        System.out.println(s1);

//        String sb = new StringBuilder(s).reverse().toString();
//        System.out.println(sb);

//        char [] ch = s.toCharArray();
//        for(int i = ch.length-1; i >= 0; i--) {
//            System.out.print(ch[i]);
//        }

//        char [] ch = s.toCharArray();
//        int left = 0;
//        int right = ch.length-1;
//
//        while(left < right) {
//            char temp = ch[left];
//            ch[left] = ch[right];
//            ch[right] = temp;
//
//            left++;
//            right--;
//        }
//        System.out.println(new String(ch));

//...................................using stream api........................

//        String reverse = s.chars().mapToObj(c -> String.valueOf((char)c))
//                .reduce("",(a,b) -> b + a);
//        System.out.println(reverse);

        String s1 = IntStream.range(0, s.length())
                .mapToObj(i -> String.valueOf(s.charAt(s.length()-1-i)))
                .collect(Collectors.joining());

        System.out.println(s1);
    }

}
