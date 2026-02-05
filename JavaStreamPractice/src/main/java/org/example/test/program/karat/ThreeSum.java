package org.example.test.program.karat;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ThreeSum {

    public static void main(String[] args){

        /*
            Input: arr[] = [1, 4, 45, 6, 10, 8], target = 13
            Output: true
            Explanation: The triplet [1, 4, 8] sums up to 13
        * */
        ThreeSum obj = new ThreeSum();
        int[] arr = {1, 4, 45, 6, 10, 8};
        int target = 17;

        List<Integer> answer = obj.checkSum(arr, target);
        answer.forEach(System.out::println);
    }

    public List<Integer> checkSum(int[] arr,int target){

        List<Integer> answer = new ArrayList<>();

        Arrays.sort(arr);

            for(int i=0;i< arr.length;i++){

                int diff = target-arr[i];
                int left=i+1;
                int right=arr.length-1;

                System.out.println("<:diff "+diff);

                while (left<right){

                    System.out.println(arr[left]+" * "+arr[right]);

                    int sum =(arr[left]+arr[right]);

                    System.out.println("<:sum "+sum);

                    if(sum==diff){
                        answer.add(arr[i]);
                        answer.add(arr[left]);
                        answer.add(arr[right]);
                    }
                    if(sum<diff){
                        left++;
                    }else{
                        right--;
                    }

                }

            }

        return answer;

    }

}
