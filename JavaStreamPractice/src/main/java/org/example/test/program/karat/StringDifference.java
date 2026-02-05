package org.example.test.program.karat;

import java.util.ArrayList;
import java.util.List;

public class StringDifference {


    public static void main(String[] args){

        StringDifference obj = new StringDifference();

        String str1 = "abcxyz";
        String str2 = "abcxyzi";

        char ch = obj.findDiff(str1,str2);
        System.out.println("<: "+ch);

        System.out.println(" ************** ");
        String string1 = "This is a long string with some variation.";
        String string2 = "This is a long string with some other variations.";
        List<String> answer = obj.findStringDifference(string1,string2);
        answer.forEach(System.out::println);

    }

    public char findDiff(String str1, String str2){
        char answer=0;
        for(Character c : str1.toCharArray()){
            answer ^=c;
        }
        for(Character c : str2.toCharArray()){
            answer ^=c;
        }
        return answer;
    }

    public List<String> findStringDifference(String str1, String str2){

        List<String> difference = new ArrayList<>();

        int min = Math.min(str1.length(),str2.length());

        for(int i=0;i<min;i++){
            if(str1.charAt(i)!=str2.charAt(i)){
                difference.add("Difference in "+i+": "+str1.charAt(i)+" * "+str2.charAt(i));
            }
        }

        if(str1.length()!=str2.length()){

            String longStr = (str1.length()>str2.length()) ? str1:str2;



            difference.add(longStr.substring(min,longStr.length()));



        }

        return difference;
    }

}
