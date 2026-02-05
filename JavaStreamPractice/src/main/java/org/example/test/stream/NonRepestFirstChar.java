package org.example.test.stream;

/*Input: "geeksforgeeks"
Output: 'f'*/

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class NonRepestFirstChar {

    String input = "geeksforgeeks";

    public static void main(String[] args){

        String input = "geeksforgeeks";
       LinkedHashMap<Character,Long> map =input.chars().mapToObj(e->(char)e).collect(Collectors.groupingBy(e->e, LinkedHashMap::new,Collectors.counting()));

        // 2. Stream the map entries, filter for count 1, and find the first key
        Optional<Character> firstNonRepeat = map.entrySet().stream()
                .filter(entry -> entry.getValue() == 1L)
                .map(Map.Entry::getKey)
                .findFirst();

        System.out.println("<::: "+firstNonRepeat.get());
    }


}
