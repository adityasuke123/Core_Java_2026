package com.practice.arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MoveAllZeroToEnd {
    public static void main(String[] args) {
        int [] arr = {56,87,90,0,98,0,12,4,34,0,98};

//..................................using core java............................................
//
        int [] result = new int [arr.length];

        int count = 0;

        for(int num : arr) {
            if(num != 0) {
                result[count++] = num;
            }
        }
        for(int num : arr) {
            if(num == 0) {
                result[count++] = 0;
            }
        }
        System.out.println(Arrays.toString(result));

//.................................using stream api.........................................
//
//        List<Integer> list = new ArrayList<>();
//
//        for(int num : arr) {
//            if(num != 0) {
//                list.add(num);
//            }
//        }
//
//        for(int num : arr) {
//            if(num == 0) {
//                list.add(0);
//            }
//        }
//
//        System.out.println(list);
    }
}
