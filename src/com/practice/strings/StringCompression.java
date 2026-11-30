package com.practice.strings;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class StringCompression {
    public static void main(String[] args) {
        String s = "aaabbc";

//..........................using core java....................................
//        Map<Character, Integer> map = new HashMap<>();
//
//        for(char ch : s.toCharArray()) {
//            if(ch != ' ') {
//                map.put(ch, map.getOrDefault(ch, 0)+1);
//            }
//        }
//
//        StringBuilder sb = new StringBuilder();
//
//        for(Map.Entry<Character, Integer> entry : map.entrySet()) {
//            sb.append(entry.getKey());
//            sb.append(entry.getValue());
//        }
//        System.out.println(sb);

//....................................using stream api..................................

//        String result = s.chars().mapToObj(c -> (char)c).collect(
//                Collectors.groupingBy(Function.identity(), LinkedHashMap:: new, Collectors.counting())
//        ).entrySet().stream().map(e -> e.getKey()+String.valueOf(e.getValue()))
//                .collect(Collectors.joining());
//
//        System.out.println(result);
    }
}
