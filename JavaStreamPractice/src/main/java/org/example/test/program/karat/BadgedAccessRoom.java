package org.example.test.program.karat;

import java.util.*;
import java.util.stream.Collectors;

record LogsRec(String employee, String time){}

public class BadgedAccessRoom {

    public static void main(String[] args){

        BadgedAccessRoom obj= new BadgedAccessRoom();

        LogsRec[] badge_times = {new LogsRec("Paul", "1355"),
        new LogsRec("John", "835"),
        new LogsRec("John", "830"),
        new LogsRec("Paul", "1315"),
        new LogsRec("John", "1615"),
        new LogsRec("John", "1640"),
        new LogsRec("Paul", "1405"),
        new LogsRec("John", "855"),
        new LogsRec("John", "930"),
        new LogsRec("John", "915"),
        new LogsRec("John", "730"),
        new LogsRec("John", "940"),
        new LogsRec("Jennifer", "1335"),
        new LogsRec("Jennifer", "730"),
        new LogsRec("John", "1630"),
        new LogsRec("Jennifer", "5")
            };

        Map<String, Set<Integer>> result = obj.findBadgedAccess( badge_times);

        result.forEach((key, value)->System.out.println(key+" "+value));

    }

    public Map<String, Set<Integer>> findBadgedAccess(LogsRec[] badge_times){

        Map<String,ArrayList<Integer>> entryRecordMap = new HashMap<>();
        Map<String,Set<Integer>> answer = new HashMap<>();
        for(LogsRec record : badge_times){
            ArrayList<Integer> time = entryRecordMap.getOrDefault(record.employee(),new ArrayList<>());
            time.add(Integer.parseInt(record.time()));
            entryRecordMap.put(record.employee(),time);
        }



        for(Map.Entry<String, ArrayList<Integer>> entryRec : entryRecordMap.entrySet()){

            String emp = entryRec.getKey();
            List<Integer> timeSet = entryRec.getValue().stream().sorted().collect(Collectors.toList());

            for(int i=0;i<timeSet.size()-1;i++){
                int diff = timeSet.get(i+1)-timeSet.get(i);
                if(diff<=60){
                    Set<Integer> time = answer.getOrDefault(emp,new LinkedHashSet()); //LinkedHashSet to preserve insertion order..
                    time.add(timeSet.get(i));
                    time.add(timeSet.get(i+1));
                    answer.put(emp,time);
                }
            }
        }
        return answer;
    }
}
