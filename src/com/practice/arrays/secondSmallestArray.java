package com.practice.arrays;

import java.util.Arrays;

public class secondSmallestArray {
    public static void main(String[] args) {
        int [] arr = {54,78,0,909,0,88,56,65,22,4};
//..........................basic approach......................................
//        int smallest = Integer.MAX_VALUE;
//        int secondSmallest = Integer.MAX_VALUE;
//
//        for(int num : arr) {
//            if(num < smallest) {
//                secondSmallest = smallest;
//                smallest = num;
//            }
//            else if(num < secondSmallest && num != smallest) {
//                secondSmallest = num;
//            }
//        }
//        System.out.println(smallest);
//        System.out.println(secondSmallest);

//............................using stream api...........................................

//        int num = Arrays.stream(arr).boxed().distinct().sorted().skip(1).findFirst().orElse(0);
//        System.out.println(num);
    }
}
