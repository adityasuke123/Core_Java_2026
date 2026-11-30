package com.practice.strings;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class CharacterWithMaxFreq {
    public static void main(String[] args) {
        String str = "shashikantsuke";

//..............................using core java...........................................

//        char maxChar = ' ';
//        int maxCount = 0;
//
//        int count = 0;
//        for(int i = 0; i <= str.length()-1; i++) {
//            count = 0;
//            for(int j = 0; j <= str.length()-1; j++) {
//                if(str.charAt(i) == str.charAt(j)) {
//                    count++;
//                }
//            }
//            if(count > maxCount) {
//                maxCount = count;
//                maxChar = str.charAt(i);
//            }
//        }
//
//        System.out.println(maxChar+":"+maxCount);

//..............................using collection framework.................................
//        Map<Character, Integer> map = new HashMap<>();
//        int maxCount = 0;
//        char maxChar = ' ';
//
//        for(char ch : str.toCharArray()) {
//            if(ch != ' ') {
//                map.put(ch, map.getOrDefault(ch, 0)+1);
//            }
//        }
//        for(Map.Entry<Character, Integer> entry : map.entrySet()) {
//            if(entry.getValue() > maxCount) {
//                maxCount = entry.getValue();
//                maxChar = entry.getKey();
//            }
//        }
//
//        System.out.println(maxChar +":"+ maxCount);
//
//........................................using stream api....................................
//
//        Map<Character, Long> map = str.chars().mapToObj(c -> (char) c).collect(
//                Collectors.groupingBy(Function.identity(), Collectors.counting())
//        );
//
//        Map.Entry<Character, Long> result = map.entrySet().stream()
//                .max(Map.Entry.comparingByValue()).orElse(null);
//
//        System.out.println(result.getKey()+":"+result.getValue());
    }
}
