package com.practice.strings;

import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

public class DuplicateCharString {
    public static void main(String[] args) {
        String str = "aditya shashikant suke";

//.............................using core java........................................
//
//        Set<Character> set = new HashSet<>();
//
//        for(int i = 0; i <= str.length()-1; i++) {
//
//            char ch1 = str.charAt(i);
//            if (ch1 == ' ') {
//                continue;
//            }
//
//            for(int j = i+1; j <= str.length()-1; j++) {
//
//                char ch2 = str.charAt(j);
//                if(ch1 == ch2) {
//                    set.add(ch1);
//
//
//                }
//            }
//
//        }
//        System.out.println(set);

//.............................using collection framework..............................
//        Map<Character, Integer> map = new LinkedHashMap<>();
//
//        for(char ch : str.toCharArray()) {
//            if(ch != ' ') {
//                map.put(ch, map.getOrDefault(ch, 0) + 1);
//            }
//        }
//        for(Map.Entry<Character, Integer> entry : map.entrySet()) {
//            if(entry.getValue() > 1) {
//                System.out.println(entry.getKey());
//            }
//        }
//
//        Set<Character> set1 = new HashSet<>();
//        Set<Character> set2 = new HashSet<>();
//
//        for(char ch : str.toCharArray()) {
//            if(!set1.add(ch) && ch != ' ') {
//                set2.add(ch);
//            }
//        }
//        System.out.println(set2);
//....................................using stream api.................................
//
//        Set<Character> set = str.chars().mapToObj(c -> (char)c).collect(Collectors.groupingBy(
//                Function.identity(), Collectors.counting()
//        )).entrySet().stream().filter(n -> n.getValue() > 1).map(Map.Entry::getKey)
//                .collect(Collectors.toSet());
//        System.out.println(set);

//        Map<Character, Long> map  = str.chars().mapToObj(c ->(char)c).collect(Collectors.groupingBy(
//                Function.identity(), Collectors.counting()
//        )).entrySet().stream().filter(n -> n.getValue() > 1)
//                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
//
//        System.out.println(map);
    }
}
