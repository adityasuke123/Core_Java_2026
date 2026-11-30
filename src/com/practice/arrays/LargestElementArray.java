package com.practice.arrays;

import java.util.Arrays;

public class LargestElementArray {
    public static void main(String[] args) {
        int [] arr = {56,98,12,5,4,0,98,68,12,54,5,113,86,56};
//........................largest element.................................................
//        int largest = arr[0];
//
//
//        for(int i = 0; i <= arr.length-1; i++) {
//            if(arr[i] > largest) {
//                largest = arr[i];
//            }
//
//        }
//        System.out.println(largest);

//...................................................................................
//        Arrays.sort(arr);
//        System.out.println(arr[arr.length-1]);

//........................using stream api...........................................
//        int num = Arrays.stream(arr).max().orElse(0);
//        System.out.println(num);

//.............................using advance for loop.................................

        int largest = arr[0];

        for(int num : arr) {
            if(num > largest) {
                largest = num;
            }
        }
        System.out.println(largest);
    }
}
