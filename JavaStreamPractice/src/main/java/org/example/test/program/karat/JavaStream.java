package org.example.test.program.karat;

import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

public class JavaStream {

    public static void main(String[] args){

        //Write code to check if a string has all unique characters.
        String str = "abcxyzijk";

        Set<Character> charSet;
        charSet = str.chars().mapToObj(e->(char)e).collect(Collectors.toSet());

        charSet.forEach(System.out::println);

        System.out.println("\n\n* str "+str.length());
        System.out.println("* charSet "+charSet.size());

        if(charSet.size()<str.length()){
            System.out.println("Contain duplicate");
        }else{
            System.out.println("Contain uniqe");
        }



    }

}
