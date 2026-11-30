package com.practice.arrays;

import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class ReverseArray {
    public static void main(String[] args) {
        int [] arr = {1,3,66,33,90,87,46,8,42,12};
//..................basic approach.................................................
//        for(int i = arr.length-1; i >= 0; i--) {
//            System.out.println(arr[i]);
//        }
//  ..................two pointer approach....................................................
//        int left = 0;
//        int right = arr.length-1;
//        int temp = 0;
//
//        while(left < right) {
//            temp = arr[left];
//            arr[left] = arr[right];
//            arr[right] = temp;
//
//            left++;
//            right--;
//        }
//        System.out.println(Arrays.toString(arr));
//............ Stream API .....................................................
//          int [] arr1 = IntStream.range(0, arr.length).map(i -> arr[arr.length-1-i]).toArray();
//          System.out.println(Arrays.toString(arr1));

//..............................Collection Framework.........................................
//            List<Integer> list1 = Arrays.stream(arr).boxed().collect(Collectors.toList());
//        Collections.reverse(list1);
//        System.out.println(list1);

    }
}
