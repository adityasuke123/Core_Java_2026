package com.practice.arrays;

import java.util.*;
import java.util.stream.IntStream;

public class MergedTwoSortedArray {
    public static void main(String[] args) {
        int [] arr1 = {12,0,99,8,0,76,46,0,25};
        int [] arr2 = {78,0,98,7,65,45,77,89,64,24,65};

//..........................using basic java .............................................
//
//        Arrays.sort(arr1);
//        Arrays.sort(arr2);
        int i = 0;
        int j = 0;
        int k = 0;
        int [] result = new int [arr1.length + arr2.length];

        while(i < arr1.length && j < arr2.length) {
            if(arr1[i] < arr2[j]) {
                result[k++] = arr1[i++];
            }
            else {
                result[k++] = arr2[j++];
            }
        }
        while(i < arr1.length) {
            result[k++] = arr1[i++];
        }
        while(j < arr2.length) {
            result[k++] = arr2[j++];
        }
        System.out.println(Arrays.toString(result));

//        int [] result = new int[arr1.length + arr2.length];
//
//        int count = 0;
//
//        for(int num : arr1) {
//            result[count++] = num;
//        }
//        for(int num : arr2) {
//            result[count++] = num;
//        }
//        System.out.println(Arrays.toString(result));

//...............................using collection framework..............................
//        Arrays.sort(arr1);
//        Arrays.sort(arr2);
//
//        List<Integer> set = new ArrayList<>();
//
//        for(int num : arr1) {
//            set.add(num);
//        }
//        for(int num : arr2) {
//            set.add(num);
//        }
//        System.out.println(set);

//...................................using stream api........................................
//            int [] num = IntStream.concat(Arrays.stream(arr1), Arrays.stream(arr2)).toArray();
//
//        System.out.println(Arrays.toString(num));
    }
}