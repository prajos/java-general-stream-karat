package org.example.test.program.karat;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class TwoSum {

    public static Map<Integer,Integer> checkSum(int num[], int target){

        Map<Integer,Integer> answer = new HashMap<>();


        for (int i = 0; i < num.length; i++) {

            int check = target-num[i];
            if(answer.containsKey(check)){
                System.out.println(check+"  "+answer.get(check));
                System.out.println(num[i]+"  "+i);
                return Map.of(i,answer.get(check));
            }else{
                answer.put(num[i],i);
            }

        }

        return null;
    }

    public static void main(String[] args) {

        System.out.println("TEST: "+checkSum(new int[]{2, 3, 4, 5, 7, 1},9));

        System.out.println("TEST: ** ");
        function(new int[]{2, 3, 4, 5, 7, 1},9);

    }

    public static void function(int[] arr, int target){

        Set<Integer> setNum = new HashSet<>();
        int diff =0;

        for(int i=0;i<arr.length;i++){

            diff = target-arr[i];

            if(setNum.contains(diff)){
                System.out.println(arr[i]+" + "+diff+" = "+target);
            }else{
                setNum.add(arr[i]);
            }

        }



    }

}
