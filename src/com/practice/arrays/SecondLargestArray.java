package com.practice.arrays;

import java.util.Arrays;
import java.util.Comparator;

public class SecondLargestArray {
    public static void main(String[] args) {
        int [] arr = {12,65,7,0,99,0,87,5,35,123,123};
//.......................using basic java................................................
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for(int num : arr) {
            if(num > largest) {
                secondLargest = largest;
                largest = num;
            }
            else if(num > secondLargest && num != largest) {
                secondLargest = num;
            }
        }
        System.out.println(largest);
        System.out.println(secondLargest);

//.........................using stream api..........................................
//        int num = Arrays.stream(arr).boxed().distinct().sorted(Comparator.reverseOrder()).skip(1)
//                .findFirst().orElse(0);
//
//        System.out.println(num);
    }
}
