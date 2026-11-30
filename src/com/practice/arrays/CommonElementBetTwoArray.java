package com.practice.arrays;

import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.stream.Collectors;

public class CommonElementBetTwoArray {
    public static void main(String[] args) {
        int [] arr1 = {12,13,14,15,16,17,18,16,15,14,17};
        int [] arr2 = {15,15,17,16,17,78,34,65,14};

        //12,76,90
//...............................using two pointer approach..............................
        int i = 0;
        int j = 0;

        Set<Integer> set = new HashSet<>();

        Arrays.sort(arr1);
        Arrays.sort(arr2);

        while(i < arr1.length && j < arr2.length) {
            if(arr1[i] == arr2[j]) {
                set.add(arr1[i]);
                i++;
                j++;
            }
            else if(arr1[i] < arr2[j]) {
                i++;
            }
            else {
                j++;
            }
        }
        System.out.println(set);
//
//        for(int i = 0; i <= arr1.length-1; i++) {
//            for(int j = 0; j <= arr2.length-1; j++) {
//                if(arr1[i] == arr2[j]) {
//                    System.out.println(arr1[i]);
//                    break;
//                }
//            }
//        }
//................................using collection framework...............................
//
//        Set<Integer> set1 = new HashSet<>();
//        Set<Integer> set2 = new HashSet<>();
//
//        for(int num : arr1) {
//            set1.add(num);
//        }
//        for(int num : arr2) {
//            if (set1.contains(num)) {
//                set2.add(num);
//            }
//        }
//        System.out.println(set2);
//............................using stream api............................................
//
//        Set<Integer> set1 = Arrays.stream(arr1).boxed().collect(Collectors.toSet());
//
//        Set<Integer> set2 = Arrays.stream(arr2).boxed().collect(Collectors.toSet());
//
//        set1.retainAll(set2);
//        System.out.println(set1);

    }
}
