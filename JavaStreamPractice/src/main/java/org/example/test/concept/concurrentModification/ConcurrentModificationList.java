package org.example.test.concept.concurrentModification;

import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;

public class ConcurrentModificationList {


    public static void main(String[] args){

        ArrayList<String> strList = new ArrayList<>();
        strList.add("A");
        strList.add("B");
        strList.add("C");
        strList.add("D");

        // ListIterator
        ListIterator<String> iterator = strList.listIterator();
        while(iterator.hasNext()){
            String str = iterator.next();
            if(str.equals("B")){
                iterator.remove();
                iterator.add("Z");
            }
        }
        System.out.println("< ListIterator :  "+strList);

        // CopyOnWriteArrayList
        List<String> strList2 = new CopyOnWriteArrayList();
        strList2.addAll(Arrays.asList("A","B","C","D","E"));
        for (String str : strList2){
            if(str.equals("B")){
                strList2.remove("B");
                strList2.add("Z");
            }
        }
        System.out.println("* CopyOnWriteArrayList :  "+strList2);
    }
}
