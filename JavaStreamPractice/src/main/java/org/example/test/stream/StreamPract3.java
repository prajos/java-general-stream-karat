package org.example.test.stream;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class StreamPract3 {

    public static void main(String args[]){

        //1: Find multiply by 5
        List<Integer> intList  = Arrays.asList(10,20,2,4,3,5,15,13);
        intList.stream().filter(ele->ele%5==0).toList().forEach(ele->System.out.println("<: "+ele));

        //2: Reverse String
        String str = "Hello my name is Pratik";
        String reverse  = Arrays.stream(str.split(" "))
                .map(ele->new StringBuilder(ele).reverse())
                .collect(Collectors.joining(" "));
        System.out.println(reverse);

        String str2 = "Pratik"; //deified palindrom use
//        String reverseStr = IntStream.range(0,str2.length())
//                .mapToObj(ele -> str2.charAt(str2.length()-1-ele))
//                .map(String::valueOf)
//                .collect(Collectors.joining());

        //System.out.println("<<*** "+reverseStr);

        String rever = IntStream.range(0,str2.length())
                .mapToObj(e->str2.charAt(str2.length()-1-e))
                .map(String::valueOf)
                .collect(Collectors.joining());


    }

}
