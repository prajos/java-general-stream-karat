package org.example.test.program.karat;

import java.util.Map;
import java.util.stream.Collectors;
public class HashMapCharactersCount {

    public static void main(String[] args) {

        String test = "amexatossyntel";
        Map<Character,Long> mapValue = test.chars()
                .mapToObj(e->(char)e)
                .collect(Collectors.groupingBy(e->e,Collectors.counting()));

        mapValue.forEach((k,v)->{
            System.out.println(k+" - "+v);
        });

    }
}

