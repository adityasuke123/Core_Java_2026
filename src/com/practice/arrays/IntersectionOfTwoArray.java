package com.practice.arrays;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

public class IntersectionOfTwoArray {
    public static void main(String[] args) {
        int [] num1 = {12,65,687,0};
        int [] num2 = {65,78,687,34,56};

//.......................................using basic java.........................
//
//        int i = 0;
//        int j = 0;
//
//        Arrays.sort(num1);
//        Arrays.sort(num2);
//
//        Set<Integer> set = new HashSet<>();
//
//        while(i < num1.length && j < num2.length) {
//            if(num1[i] == num2[j]){
//                set.add(num1[i]);
//                i++;
//                j++;
//            }
//            else if(num1[i] < num2[j]) {
//                i++;
//            }
//            else {
//                j++;
//            }
//        }
//        System.out.println(set);

//...................................using collection framework...............

//        Set<Integer> set1 = new HashSet<>();
//        Set<Integer> set2 = new HashSet<>();
//
//        for(int num : num1) {
//            set1.add(num);
//        }
//        for(int num : num2) {
//            if(set1.contains(num)) {
//                set2.add(num);
//            }
//        }
//        System.out.println(set2);
//.......................................using stream api......................
//        Set<Integer> set1 = Arrays.stream(num1).boxed().collect(Collectors.toSet());
//        Set<Integer> set2 = Arrays.stream(num2).boxed().collect(Collectors.toSet());
//
//        set1.retainAll(set2);
//        System.out.println(set1);

    }
}
