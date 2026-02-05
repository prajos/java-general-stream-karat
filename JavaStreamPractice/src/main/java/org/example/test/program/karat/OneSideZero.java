package org.example.test.program.karat;

import java.util.Arrays;

public class OneSideZero {

    public static void main(String[] args){


        int[] arr = {1,0,5,0,6,0,8,0,9};

        for (int i = 0; i < arr.length;i++) {
            if (arr[i]==0) {
                for(int j = i+1; j < arr.length;j++) {
                    if(arr[j]!=0) {
                        int temp = arr[i];
                        arr[i]=arr[j];
                        arr[j]=temp;
                        break;
                    }
                }
            }
        }

        Arrays.stream(arr).forEach(System.out::println);

    }

}
