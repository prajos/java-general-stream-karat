package org.example.test.stream;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class StreamPract
{

    public static void main(String[] args){

        //1: Remove duplicate
        List<String> strlist = Arrays.asList("Apple","Banana","Apple","Orange","Banana");
        //Preserve insert order USE distinct()
        strlist.stream().distinct().forEach(System.out::println);
        System.out.println("\n\n\n");
        //With set, but insert not preserve
        strlist.stream().collect(Collectors.toSet()).forEach(System.out::println);

        //2: Start not with 1
        System.out.println("\n**********************************************");
        List<Integer> intList = Arrays.asList(11,22,33,44,10,11,223,111, 133,55);
        intList.stream().filter(e->!String.valueOf(e).startsWith("1")).forEach(System.out::println);

        //3:JOIN Two Stream : concat
        System.out.println("\n**********************************************");
        List<String> list1 = Arrays.asList("Pune","Nagpur","Mumbai","Surat");
        List<String> list2 = Arrays.asList("Surat","Rajkot","Vapi","Pune");
        Set<String> list3 = Stream.concat(list1.stream(),list2.stream()).collect(Collectors.toSet());
        System.out.println(list3);

        //4: JOIN and SHORT REVERSE
        System.out.println("\n**********************************************");
        List<Integer> list4 = Arrays.asList(1,3,5,7,9);
        List<Integer> list5 = Arrays.asList(2,4,6,8,10);
        List<Integer> list6 = Stream.concat(list4.stream(),list5.stream()).sorted(Comparator.reverseOrder()).toList();
        list6.forEach(System.out::println);

        //5: Is Prime
        System.out.println("\n**********************************************");
        List<Integer> list7 = Arrays.asList(1,2,3,4,5,6,7,8,9,10,11,13,17,19,20,21);
        list7.stream().filter(StreamPract::isPrime).forEach(System.out::println);

        //6: Peek, debug in stream
        System.out.println("\n**********************************************");
        List<String> strList = Arrays.asList("Pratik","Kinjal","Vihana","Jorge");

        /*strList.stream().peek(e->System.out.println("Before: "+e))
                .map(e->e.toUpperCase()).peek(e->System.out.println("After: "+e)).toList();*/

        //7: Start with number.. Character.isDigit(e.charAt(0))
        List<String> strList2 = Arrays.asList("Pratik","1Kinjal","Vihana","2Jorge");
        strList2.stream().filter(e->Character.isDigit(e.charAt(0))).forEach(System.out::print);

        //8: Palindrome
        System.out.println("\n**********************************************");
        String nm = "abccba";
        boolean palindrome = IntStream.range(0,nm.length()/2).allMatch(i->nm.charAt(i)==nm.charAt(nm.length()-1-i));
        System.out.println(palindrome);

        //9: Decimal descending
        System.out.println("\n**********************************************");
        List<Double> doubleList = Arrays.asList(11.47,1.75,2.25,2.75,3.78,3.52,12.92,80.92);
        doubleList.stream().sorted(Comparator.reverseOrder()).forEach(System.out::println);
        //Third highest element
        System.out.println("<:: "+doubleList.stream().sorted().skip(doubleList.size()-3).findFirst().get());
        //Third smallest number
        System.out.println(doubleList.stream().sorted(Comparator.reverseOrder()).skip(doubleList.size()-3).findFirst().get());

        //10: Last element
        System.out.println("\n**********************************************");
        int[] arr = {10,20,30,40,50,60,70};
        Arrays.stream(arr).skip(arr.length-1).findFirst().ifPresent(System.out::println);

        //11: Joining
        System.out.println("\n**********************************************");
        String[] strArr = {"Pratik", "Kinjal", "Vihana", "Gorge"};
        String answer = Arrays.stream(strArr).collect(Collectors.joining(",","[","]"));
        System.out.println(answer);

        //12: Sum of first two... limit(2).mapToInt(Integer::intValue)
        System.out.println("\n**********************************************");
        List<Integer> intList2 = Arrays.asList(10,20,30,40,50,60,70,80,90);
        System.out.println("Sum first two: "+intList2.stream().limit(2).mapToInt(Integer::intValue).sum());
        System.out.println("Average: "+intList2.stream().mapToInt(Integer::intValue).average());
        System.out.println("Multi: "+intList2.stream().limit(3).reduce((e1,e2)->e1*e2).get());

        //13: Sum of unique number
        System.out.println("\n**********************************************");
        List<Integer> intList3 = Arrays.asList(1,2,3,4,5,6,1,2,3,4);
        Map<Integer,Long> intCount = intList3.stream().collect(Collectors.groupingBy(e->e,Collectors.counting()));
        int ans = intCount.keySet().stream().filter(e->intCount.get(e)==1).mapToInt(Integer::intValue).sum();
        System.out.println("SUM: "+ans);

    }

    static boolean isPrime(int n){
        // Corner case
        if (n <= 1)
            return false;

        // Check from 2 to sqrt(n)
        /*for (int i = 2; i <= Math.sqrt(n); i++)
            if (n % i == 0)
                return false;*/
        return IntStream.range(2,(int)Math.sqrt(n)).noneMatch(i->n%i==0);
    }

}
