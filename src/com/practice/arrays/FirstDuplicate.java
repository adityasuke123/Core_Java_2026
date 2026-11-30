package com.practice.arrays;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FirstDuplicate {
    public static void main(String[] args) {
        int [] arr = {12,54,89,70,98,57,90,67,57,70};
//......................using core java................................................
//        for(int i = 0; i <= arr.length-1; i++) {
//            for(int j = i+1; j <= arr.length-1; j++) {
//                if(arr[i] == arr[j]) {
//                    System.out.println(arr[i]);
//                    return;
//                }
//
//            }
//        }

//........................using collection framework....................................

//            Set<Integer> set = new LinkedHashSet<>();
//            for(int num : arr) {
//                if(!set.add(num)) {
//                    System.out.println(num);
//                    break;
//                }
//            }
//            Map<Integer, Integer> map = new LinkedHashMap<>();

//            for(int num : arr) {
//                map.put(num, map.getOrDefault(num, 0)+1);
//            }
//            for(Map.Entry<Integer, Integer> entry : map.entrySet()) {
//                if(entry.getValue() > 1) {
//                    System.out.println(entry.getKey());
//                    break;
//                }
//            }

//...........................using stream api...........................................

//        Arrays.stream(arr).boxed().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
//                .entrySet().stream().filter(n -> n.getValue() > 1)
//                .findFirst().ifPresent(entry -> System.out.println(entry.getKey()));
//
//        Set<Integer> set = new LinkedHashSet<>();
//        Arrays.stream(arr).boxed().filter(n -> !set.add(n)).findFirst().ifPresent(System.out::println);

//         Arrays.stream(arr).boxed().collect(Collectors.groupingBy(Function.identity(), Collectors.counting())).entrySet()
//                 .stream().filter(n -> n.getValue() > 1).findFirst().ifPresent(System.out::println);
//
         Map<Integer, Long> map = Arrays.stream(arr).boxed().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

                 map.entrySet()
                 .stream().filter(n -> n.getValue() > 1)
                         .findFirst().ifPresent(System.out::println);

    }
}
