package org.example.test.program.karat;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LongestIncreasingSubsequence {

    public void findAnswer(int[] input){

        List<Integer> listVal = new ArrayList<>();
        Map<Integer,List<Integer>> ans = new HashMap<>();

        int count=0;
        boolean flag = false;

        for(int i=0;i<input.length;i++){
            flag = false;
            listVal.add(input[i]);
            for(int j=i;j<input.length;j++){
                if(input[i]<input[j]){
                    listVal.add(input[j]);
                    j++;
                    i++;
                }else{
                    ans.put(count++,listVal);
                    flag = true;
                    break;
                }
            }
            if(flag){
                //listVal.clear();
            }
        }

        ans.forEach((k,v)->System.out.println(k+"  "+v));

    }

    public static void main(String[] args){

        LongestIncreasingSubsequence obj = new LongestIncreasingSubsequence();

        System.out.println();

        int[] input ={10,9,2,5,3,7,101,18};
        // op [2,3,7,101]

        obj.findAnswer(input);

    }

}
