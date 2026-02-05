package org.example.test.program.karat;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

public class LongestSubstringWithoutRepeatingCharacters {

    public static int lengthOfLongestSubstring(String str){

        Set<Character> temp = new HashSet<>();
        HashMap<String,Integer> hm = new HashMap<>();
        //
        String ans = "";
        for(int i=0;i<str.length();i++){
            for(int j=i;j<str.length();j++){
              if(!temp.contains(str.charAt(j))){
                  temp.add(str.charAt(j));
                  ans=ans + str.charAt(j);
              }else{
                  hm.put(ans,ans.length());
              }
            }
        }

        hm.forEach((k,v)->System.out.println(k+" * "+v));



        return hm.values().stream().sorted((e1,e2)->e2-e1).findFirst().get();
    }

    public static void main(String args[]){

        String s1 = "abcabcbb";
       // System.out.println("Input: \"" + s1 + "\" -> Longest Substring Length: " + lengthOfLongestSubstring(s1)); // Output: 3

        String s2 = "pwwkew";
      //  System.out.println("Input: \"" + s2 + "\" -> Longest Substring Length: " + lengthOfLongestSubstring(s2)); // Output: 3

        String s3 = "bbbbb";
      //  System.out.println("Input: \"" + s3 + "\" -> Longest Substring Length: " + lengthOfLongestSubstring(s3)); // Output: 1

        String s4 = "geeksforgeeks";
        System.out.println("Input: \"" + s4 + "\" -> Longest Substring Length: " + lengthOfLongestSubstring(s4)); // Output: 7
    }


}
