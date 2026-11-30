package com.practice.strings;

import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

public class RemoveDuplicateChar {
    public static void main(String[] args) {
        String str = "aditya shashi";

//...............................using core java.........................................
//        boolean isMatch = false;
//        for(int i = 0; i <= str.length()-1; i++) {
//            char ch1 = str.charAt(i);
//            if (ch1 == ' ') {
//                continue;
//            }
//            isMatch = false;
//            for(int j = 0; j < i; j++) {
//                char ch2 = str.charAt(j);
//                if(ch1 == ch2) {
//                    isMatch = true;
//                    break;
//                }
//            }
//            if(isMatch) {
//                System.out.println(ch1);
//            }
//
//        }

//..............................using collection framework....................................

//        Set<Character> set = new LinkedHashSet<>();
//
//        for(char ch : str.toCharArray()) {
//            if (ch != ' ') {
//                set.add(ch);
//            }
//
//        }
//        System.out.println(set);

        Map<Character, Integer> map = new LinkedHashMap<>();
        for(char ch : str.toCharArray()) {
            if (ch != ' ') {
                map.put(ch, map.getOrDefault(ch, 0)+1);
            }
        }
        for(Map.Entry<Character, Integer> entry : map.entrySet()) {
            if(entry.getValue() == 1) {
                System.out.println(entry.getKey());
            }
        }

//...............................using stream api.........................................

//        Set<Character> set = str.chars().mapToObj(c -> (char) c).collect(
//                Collectors.groupingBy(Function.identity(), Collectors.counting())
//        ).entrySet().stream().filter(x -> x.getValue() == 1).map(Map.Entry::getKey).collect(Collectors.toSet());
//
//        System.out.println(set);

//        Set<Character> set = str.chars().mapToObj(c -> (char)c).collect(Collectors.toSet());
//        System.out.println(set);
    }
}
