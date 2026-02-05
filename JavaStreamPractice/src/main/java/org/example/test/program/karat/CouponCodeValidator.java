package org.example.test.program.karat;


import java.util.*;

public class CouponCodeValidator {

    public static Set<String> businessSet = new HashSet<>(Arrays.asList("restaurant","grocery","pharmacy","restaurant"));

    public static void main(String[] args){

        String[] code = {"SAVE20","","PHARMA_5","SAVE@20"};
        String[] businessLine = {"restaurant","grocery","pharmacy","restaurant"};
        boolean[] isActive = {true,true,true,true};

        String[] answer = validCoupan(code, businessLine, isActive);
        Arrays.stream(answer).forEach(System.out::println);

    }

    public static String[] validCoupan(String[] code, String[] businessLine, boolean[] isActive){

        if(code.length==businessLine.length && code.length==isActive.length){

            List<String> answer = new ArrayList<>();

            for(int i=0;i<isActive.length;i++){
                if(isActive[i]){
                    if(businessSet.contains(businessLine[i])){
                        if(code[i].matches("^[a-zA-Z0-9_.]+$")){
                            answer.add(code[i]);
                        }
                    }
                }

            }
            return answer.stream().toArray(String[]::new);
        }

        return null;

    }

}
