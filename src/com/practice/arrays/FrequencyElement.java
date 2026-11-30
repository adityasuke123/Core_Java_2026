package com.practice.arrays;

import javax.print.attribute.IntegerSyntax;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FrequencyElement {
    public static void main(String[] args) {
        int [] arr = {23,0,98,12,98,67,23,0,12,54,60,0};

//...............................using stream api......................................
//        Map<Integer, Long> map = Arrays.stream(arr).boxed().collect(Collectors.groupingBy(Function.identity(),
//                Collectors.counting()));
//
//        map.forEach((key, value) -> System.out.println(key+":"+value));

//...............................using collection framework................................

//        Map<Integer, Integer> map = new LinkedHashMap<>();
//
//        for(int num : arr) {
//            map.put(num, map.getOrDefault(num, 0)+1);
//        }
//
//        for(Map.Entry<Integer, Integer> entry : map.entrySet()) {
//            System.out.println(entry.getKey()+":"+entry.getValue());
//        }

//................................using core java......................................
        boolean isDuplicate = false;

        for(int i = 0; i <= arr.length-1; i++) {
            isDuplicate = false;
            for(int j = 0; j < i; j++) {
                if(arr[i] == arr[j]) {
                    isDuplicate = true;
                    break;
                }
            }
            if(isDuplicate) {
                continue;
            }
            int count = 0;

            for(int j = 0; j <= arr.length-1; j++) {
                if(arr[i] == arr[j]) {
                    count++;
                }

            }
            System.out.println(arr[i]+":"+count);
        }
    }
}
