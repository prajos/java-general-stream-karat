package org.example.test.program.karat;

/*Coding:
        1.      Given a List strings, each string int the format <User_id,resource_id,ts>
Find each user’s start and end ts for accessing any resource. Solved in n^2 * logn

        2.      Follow-up. find which resource was accessed the maximum number of times in a 5 minute window.
Return the count and the times at which it was accessed.(list of ts in that window).*/

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UserResocrceAccess {



    public static void main(String[] args){


        List<String> logs = Arrays.asList(
                "user1,resA,1000",
                "user2,resB,1050",
                "user1,resC,2000",
                "user2,resA,1100",
                "user1,resB,500"
        );


        Map<String, Long[]> answer = getUserAccessWindows(logs);

        answer.forEach((user, range) -> {
            System.out.println("User: " + user + " | Start: " + range[0] + " | End: " + range[1]);
        });

    }

    public static Map<String, Long[]> getUserAccessWindows(List<String> logs){

        Map<String, Long[]> answer = new HashMap<>();

            for(String str : logs){

                String[] log = str.split(",");
                if(log.length<3){
                    continue;
                }

                String user = log[0].trim();
                long timestamp = Long.parseLong(log[2].trim());

                if(!answer.containsKey(user)){
                    answer.put(user,new Long[]{timestamp,timestamp});
                }else{
                    Long[] range = answer.get(user);
                    if(timestamp<range[0]){
                        range[0] = timestamp;
                    }else if(range[1]>timestamp){
                        range[1] = timestamp;
                    }
                    answer.put(user,range);

                }

            }

        return answer;

    }


}
