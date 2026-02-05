package org.example.test.program.leet;

import java.util.Arrays;

public class ProductArray {

    public static void main(String args[]){

        int[] arr = {1,2,3,4};   //OP : 24, 12, 8, 6
        Integer[] answer = new Integer[arr.length];
        int pre = 1;
        int post = 1;

        for (int i = 0; i < arr.length;i++) {
            answer[i] = pre;
            pre = pre*arr[i];
        }

        for (int i = arr.length-1; i>=0; i--) {
            answer[i] = answer[i]*post;
            post = post*arr[i];
        }
        Arrays.stream(answer).forEach(System.out::println);
    }
}
