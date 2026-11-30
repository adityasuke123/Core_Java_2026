package com.practice.arrays;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class RemoveDuplicate {
    public static void main(String[] args) {
        int [] arr = {67,88,3,1,0,0,98,67,88,67};
//....................core java approach...............................................
//        boolean isDuplicate = false;
//
//        for(int i = 0; i <= arr.length-1; i++) {
//            isDuplicate = false;
//            for(int j = 0; j < i; j++) {
//                if(arr[i] == arr[j]) {
//                    isDuplicate = true;
//                    break;
//                }
//            }
//            if(!isDuplicate) {
//                System.out.println(arr[i]);
//            }
//        }

//............................collection framework approach...................................

//        Set<Integer> set = new LinkedHashSet<>();
//        for(int num : arr) {
//            set.add(num);
//        }
//        System.out.println(set);

//        Map<Integer, Integer> map = new LinkedHashMap<>();
//
//        for(int num : arr) {
//            map.put(num, map.getOrDefault(num,0)+1);
//        }
//
//        for(Map.Entry<Integer, Integer> entry : map.entrySet()) {
//            if(entry.getValue() > 1) {
//                System.out.println(entry.getKey());
//            }
//        }

//.............................using stream api.......................................

//        int [] num = Arrays.stream(arr).distinct().toArray();
//        System.out.println(Arrays.toString(num));

//        Set<Integer> set = new LinkedHashSet<>();
//          int [] num = Arrays.stream(arr).filter(n -> set.add(n)).toArray();
//        System.out.println(Arrays.toString(num));

//          Set<Integer> set = Arrays.stream(arr).boxed().collect(Collectors.toSet());
//          System.out.println(set);

//         Arrays.stream(arr).boxed().collect(
//                 Collectors.groupingBy(Function.identity(), Collectors.counting())).entrySet().stream()
//                 .filter(n -> n.getValue() > 0).map(Map.Entry::getKey)
//                 .forEach(System.out::println);

//            Map<Integer, Long> map = Arrays.stream(arr).boxed().collect(
//                    Collectors.groupingBy(Function.identity(), Collectors.counting()));
//
//                    map.entrySet().stream()
//                    .filter(n -> n.getValue() > 1)
//                    .map(Map.Entry :: getKey).forEach(System.out::println);


    }
}
