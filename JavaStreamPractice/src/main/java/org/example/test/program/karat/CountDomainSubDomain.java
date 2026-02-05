package org.example.test.program.karat;

import java.util.*;

/*

Given a count-to-domain map, return the aggregate count along with sub-domain
					Ex: Input : google.com -> 900, a.b.c.com -> 20 , b.c.com -> 30, c.com -> 10
						Output:  google.com-> 900, a.b.c.com->20,b.c.com->30,c.com->10,com->960

* */

public class CountDomainSubDomain {

    public static void main(String[] args){

        CountDomainSubDomain obj = new CountDomainSubDomain();

        Map<String, Integer> input = new HashMap<>();
        input.put("google.com", 900);
        input.put("a.b.c.com", 20);
        input.put("b.c.com", 30);
        input.put("c.com", 10);

        Map<String, Integer> result = obj.findDomainCount(input);
        //result.forEach((key,value)->System.out.println(key+" -- "+value));


    }

    public Map<String, Integer> findDomainCount(Map<String, Integer> input){

        Map<String,Integer> answer = new HashMap<>();

        for(Map.Entry<String,Integer> entry : input.entrySet()){

            String domain = entry.getKey();
            Integer count  = entry.getValue();

            System.out.println("<: "+domain);

            for(int i=0;i<domain.length();i++){
               if(domain.charAt(i)=='.'){

                   //Sub String is Important
                   String subDomain = domain.substring(i + 1);

                   answer.put(subDomain, answer.getOrDefault(subDomain,0)+count);
                  // System.out.println(subDomain+" -- "+count);
               }
            }

            answer.put(domain,answer.getOrDefault(domain, 0) + count);
        }

        return answer;

    }

}
