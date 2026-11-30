package com.practice.strings;

import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FirstRepeatingChar {
    public static void main(String[] args) {
        String str = "malurajl";

//............................using core java.......................................

//        boolean isMatch = true;
//
//        for(int i = 0; i <= str.length()-1; i++) {
//
//            char ch1 = str.charAt(i);
//            if (ch1 == ' ') {
//                continue;
//            }
//            isMatch = false;
//            for(int j = 0; j <= str.length()-1; j++) {
//                char ch2 = str.charAt(j);
//                if(i != j && ch1 == ch2) {
//                    isMatch = true;
//                    break;
//                }
//            }
//            if(isMatch) {
//                System.out.print(ch1+" ");
//
//            }
//        }

//...........................using collection framework..............................

//        Set<Character> set = new LinkedHashSet<>();
//        Set<Character> result = new LinkedHashSet<>();
//
//        for(char ch : str.toCharArray()) {
//            if(!set.add(ch)) {
//                result.add(ch);
//                break;
//            }
//        }
//        System.out.println(result);

//        Map<Character, Integer> map = new LinkedHashMap<>();
//
//        for(char ch : str.toCharArray()) {
//            if (ch == ' ') {
//                continue;
//            }
//            map.put(ch, map.getOrDefault(ch, 0)+1);
//        }
//        for(Map.Entry<Character, Integer> entry : map.entrySet()) {
//            if(entry.getValue() > 1) {
//                System.out.println(entry.getKey());
//                break;
//            }
//        }

//..............................using stream api............................................

//        Character ch = str.chars().mapToObj(c -> (char) c).collect(Collectors.groupingBy(
//                Function.identity(), LinkedHashMap :: new, Collectors.counting()
//        )).entrySet().stream().filter(n -> n.getValue() > 1).map(Map.Entry::getKey)
//                .findFirst().orElse(null);
//        System.out.println(ch);


    }
}
