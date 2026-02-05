package org.example.test.program.karat;

import java.util.Arrays;

public class StockSellMaxProfit {

    public int[] findMaxProfit(int[] input){
        int diff=0;
        int buy = 0;
        int sell = 0;
        for(int i =0;i<input.length;i++){
            for(int j=i+1;j<input.length;j++){
                    if(input[i]<input[j]){
                        int newDiff = input[j]-input[i];
                        if(diff<newDiff){
                            buy = input[i];
                            sell = input[j];
                            diff = newDiff;
                        }
                    }
            }
        }

        System.out.println(buy+" * "+sell);

        return new int[]{buy, sell};
    }

    public static void main(String[] args){

        StockSellMaxProfit obj = new StockSellMaxProfit();


        int[] arr1 = {7, 1, 5, 3, 6, 4, 2};
        System.out.println("Input: \"" + arr1 + "\" ->  " + Arrays.toString(obj.findMaxProfit(arr1)));

        int[] arr2 = {7, 1, 5, 3, 2, 4};
        System.out.println("Input: \"" + arr2 + "\" ->  " + Arrays.toString(obj.findMaxProfit(arr2)));


       obj.maxprofit(arr1);


        obj.maxprofit(arr2);

    }

    public void maxprofit(int[] arr){

        int profit=arr[0];
        int min=0;

        for(int i=0;i< arr.length;i++){

            if(min>arr[i]){
                min = arr[i];
            }

            profit  = Math.max(profit, arr[i]-min);

        }

        System.out.println("Answer***"+profit);

    }

}
