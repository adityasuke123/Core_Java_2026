package com.practice.arrays;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class UnionOfTwoArray {
    public static void main(String[] args) {
        int [] arr1 = {12,0,98,78,65,34};
        int [] arr2 = {45,90,98,7,0,65,76};
//............................using collection framework..............................
//        Set<Integer> set = new HashSet<>();
//
//        for(int num : arr1) {
//            set.add(num);
//        }
//        for(int num : arr2) {
//            set.add(num);
//        }
//
//        System.out.println(set);

//...................................using stream api.................................

//        Set<Integer> set = Stream.concat(Arrays.stream(arr1).boxed(), Arrays.stream(arr2).boxed())
//                .collect(Collectors.toSet());
//        System.out.println(set);

//            int [] num = IntStream.concat(Arrays.stream(arr1), Arrays.stream(arr2))
//                    .distinct().toArray();
//        System.out.println(Arrays.toString(num));

    }

}
