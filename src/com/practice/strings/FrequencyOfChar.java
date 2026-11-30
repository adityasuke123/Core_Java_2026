package com.practice.strings;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FrequencyOfChar {
    public static void main(String[] args) {
        String str = "aditya shashi";

//..............................using core java..................................................
//        boolean isMatch = false;
//
//        for(int i = 0; i <= str.length()-1; i++) {
//            char ch1 = str.charAt(i);
//            if (ch1 == ' ') {
//                continue;
//            }
//
//            isMatch = false;
//            for(int j = 0; j < i; j++) {
//                char ch2 = str.charAt(j);
//
//                if(ch1 == ch2) {
//                    isMatch = true;
//                    break;
//                }
//            }
//            if(isMatch) {
//                continue;
//            }
//            int count = 0;
//            for(int k = 0; k <= str.length()-1; k++) {
//                char ch3 = str.charAt(k);
//                if(ch3 == ch1) {
//                    count++;
//                }
//            }
//            System.out.println(ch1+":"+count);
//        }
//

//..............................using Collection framework............................................

//        Map<Character, Integer> map = new HashMap<>();
//
//        for(char ch : str.toCharArray()) {
//            if(ch != ' ') {
//                map.put(ch, map.getOrDefault(ch, 0)+1);
//            }
//        }
//        map.forEach((key, value) -> System.out.println(key+":"+value));

//..................................using stream api...........................................

//        Map<Character, Long> map = str.chars().mapToObj(c -> (char) c).collect(
//                Collectors.groupingBy(Function.identity(), LinkedHashMap:: new, Collectors.counting())
//
//        ).entrySet().stream().filter(x -> x.getValue() > 0)
//                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
//
//        System.out.println(map);
    }

}
