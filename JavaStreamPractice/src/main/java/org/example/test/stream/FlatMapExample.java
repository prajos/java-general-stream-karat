package org.example.test.stream;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FlatMapExample {

    public static void main(String[] args){

        List<List<Integer>> al1 = new ArrayList<>();

        al1.add(Arrays.asList(10,20,30));
        al1.add(Arrays.asList(40,50,60));
        al1.add(Arrays.asList(70,80,90));
        al1.add(Arrays.asList(75,85,95));
        al1.add(Arrays.asList(45,55,65));
        al1.add(Arrays.asList(15,25,35));

        al1.stream().flatMap(e->e.stream()).collect(Collectors.toList()).forEach(System.out::print);

        System.out.println("****\n\n");
        al1.parallelStream().forEach(e->System.out.print(" "+e));




    }

}
