package com.practice.arrays;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class CommonElementsBetThreeArray {
    public static void main(String[] args) {
        int [] arr1 = {11,13,15,17};
        int [] arr2 = {12,14,16,18,13,15};
        int [] arr3 = {13,78,90,11,17,56,15};

        Arrays.sort(arr1);
        Arrays.sort(arr2);
        Arrays.sort(arr3);

        int i = 0;
        int j = 0;
        int k = 0;

        Set<Integer> set = new HashSet<>();

        while(i < arr1.length && j < arr2.length && k < arr3.length) {
            if(arr1[i] == arr2[j] && arr2[j] == arr3[k]) {
                set.add(arr1[i]);
                i++;
                j++;
                k++;
            }
            else if(arr1[i] < arr2[j]) {
                i++;
            }
            else if(arr2[j] < arr3[k]) {
                j++;
            }
            else {
                k++;
            }
        }
        System.out.println(set);
    }
}
