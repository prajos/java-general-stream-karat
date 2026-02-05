package org.example.test.program.karat;

/*
Given two strings ransomNote and magazine, return true if ransomNote can be constructed by using the letters from magazine and false otherwise.

Each letter in magazine can only be used once in ransomNote.
        Example 1:


Input: ransomNote = "a", magazine = "b"
Output: false
Example 2:

Input: ransomNote = "aa", magazine = "ab"
Output: false
Example 3:

Input: ransomNote = "aa", magazine = "aab"
Output: true */


import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class RansomNote {

    public static void main(String[] args){

        String ransomNote = "aa";
        String magazine = "aab";
        boolean result = checkRansom(ransomNote, magazine);
        System.out.println(ransomNote+ " "+ magazine + " "+result);

    }

    public static boolean checkRansom(String ransomNote, String magazine){

        Map<Character,Long> charCount = new HashMap<>();
        charCount = magazine.chars().mapToObj(e->(char)e).collect(Collectors.groupingBy(e->e,Collectors.counting()));

        for(char ch : ransomNote.toCharArray()){
            if(charCount.containsKey(ch)){
                long count  = charCount.get(ch);
                if(count!=0){
                    count = count-1;
                    charCount.put(ch,count);
                }else{
                    return false;
                }
            }else{
                return false;
            }
        }

        return true;
    }

}
