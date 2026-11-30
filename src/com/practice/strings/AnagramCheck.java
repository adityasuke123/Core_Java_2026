package com.practice.strings;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class AnagramCheck {
    public static void main(String[] args) {
        String str1 = "eat";
        String str2 = "ate";

//........................................using core java...................................

        char [] ch1 = str1.toCharArray();
        char [] ch2 = str2.toCharArray();

        Arrays.sort(ch1);
        Arrays.sort(ch2);

        boolean isAnagram = Arrays.equals(ch1, ch2);
        System.out.println(isAnagram);

//..................................using collection framework.................................
//
//        Map<Character, Integer> map1 = new LinkedHashMap<>();
//        Map<Character, Integer> map2 = new LinkedHashMap<>();
//
//        for(char ch1 : str1.toCharArray()) {
//            map1.put(ch1, map1.getOrDefault(ch1, 0)+1);
//        }
//        for(char ch2 : str2.toCharArray()) {
//            map2.put(ch2, map2.getOrDefault(ch2, 0)+1);
//        }
//
//        if(map1.equals(map2)) {
//            System.out.println("anagram");
//        }
//        else {
//            System.out.println("not");
//        }

//...............................using stream api............................................

//        boolean isAnagram = str1.chars().mapToObj(c -> (char)c).sorted().collect(Collectors.toList())
//                .equals(str2.chars().mapToObj(c -> (char) c).sorted().collect(Collectors.toList()));
//
//        System.out.println(isAnagram);

//        Map<Character, Long> map1 = str1.chars().mapToObj(c -> (char)c).collect(Collectors.groupingBy(
//                Function.identity(), Collectors.counting()
//        ));
//        Map<Character, Long> map2 = str2.chars().mapToObj(c -> (char)c).collect(Collectors.groupingBy(
//                Function.identity(), Collectors.counting()
//        ));
//
//        if(map1.equals(map2)) {
//            System.out.println("anagram");
//        }
//        else {
//            System.out.println("not");
//        }
    }
}
