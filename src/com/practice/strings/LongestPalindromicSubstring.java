package com.practice.strings;

import java.util.Comparator;
import java.util.stream.IntStream;

public class LongestPalindromicSubstring {
    public static void main(String[] args) {
        String s = "abgxyzyxpqrsfg";

        String result = IntStream.range(0, s.length()).boxed().flatMap(i ->
                IntStream.range(i+1, s.length()+1).mapToObj(j -> s.substring(i,j)))
                .filter(str -> str.equals(new StringBuilder(str).reverse().toString()))
                .max(Comparator.comparingInt(String :: length))
                .orElse("");
        System.out.println(result);

    }
}
