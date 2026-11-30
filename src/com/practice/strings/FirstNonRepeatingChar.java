package com.practice.strings;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FirstNonRepeatingChar {
    public static void main(String[] args) {
        String str = "aditya shashi suke";

//............................using core java................................................

        boolean isMatch = true;

        for(int i = 0; i <= str.length()-1; i++) {
            isMatch = true;
            char ch1 = str.charAt(i);
            if (ch1 == ' ') {
                continue;
            }
            for(int j = 0; j <= str.length()-1; j++) {
                char ch2 = str.charAt(j);
                if(i != j && ch1 == ch2) {
                    isMatch = false;
                    break;
                }
            }
            if(isMatch) {
                System.out.print(ch1+" ");
                break;
            }

        }

//............................using collection framework.....................................
//        Map<Character, Integer> map = new LinkedHashMap<>();
//
//        for(char ch : str.toCharArray()) {
//            if(ch != ' ') {
//                map.put(ch, map.getOrDefault(ch, 0)+1);
//            }
//        }
//        for(Map.Entry<Character, Integer> entry : map.entrySet()) {
//            if(entry.getValue() == 1) {
//                System.out.println(entry.getKey());
//                break;
//            }
//        }



//..................................using stream api........................................

//        Character ch = str.chars().mapToObj(c -> (char)c).collect(Collectors.groupingBy(
//                Function.identity(), LinkedHashMap :: new, Collectors.counting()
//        )).entrySet().stream().filter(n -> n.getValue() == 1).map(Map.Entry :: getKey)
//                .findFirst().orElse(null);
//        System.out.println(ch);
    }
}
