package com.practice.strings;

import java.util.stream.Collectors;

public class RemoveWhiteSpaces {
    public static void main(String[] args) {
        String str = "aditya shashi suke";

//..........................using core java...................................................
//        String str1 = str.replaceAll("\\s+","");
//        System.out.println(str1);

//.............................using stream api.............................................
//
//        String str1 = str.chars().filter(i -> !Character.isWhitespace(i))
//                .mapToObj(i -> String.valueOf((char)i)).collect(Collectors.joining());
//        System.out.println(str1);
    }
}
