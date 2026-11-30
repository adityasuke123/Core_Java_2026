package com.practice.arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;

public class AllNegElementToRight {
    public static void main(String[] args) {
        int [] arr = {12,54,-12,-67,-9,76,45,0,-90};
//.............................using core java......................................

//        int [] result = new int [arr.length];
//
//        int count = 0;
//
//        for(int num : arr) {
//            if(num >= 0) {
//                result[count++] = num;
//            }
//        }
//        for(int num : arr) {
//            if(num < 0) {
//                result[count++] = num;
//            }
//        }
//
//        System.out.println(Arrays.toString(result));


//..............................using collection framework.................................

//        List<Integer> list = new ArrayList<>();
//
//        for(int num : arr) {
//            if(num < 0) {
//                list.add(num);
//            }
//        }
//        for(int num : arr) {
//            if(num >= 0) {
//                list.add(num);
//            }
//        }
//        System.out.println(list);
//..............................using stream api..........................................
//
//        int [] num = IntStream.concat(Arrays.stream(arr).filter(n -> n < 0),
//                Arrays.stream(arr).filter(n -> n >= 0)).toArray();
//
//        System.out.println(Arrays.toString(num));
    }

}
