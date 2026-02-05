package org.example.test.concept.concurrentModification;

import java.util.HashMap;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ConcurrentModificationMap {


    /*Fail-Fast Iterators:
    Fail-fast iterators immediately throw a ConcurrentModificationException if a
    structural modification (adding, removing, or changing elements in a way that alters the collection's
    size or internal structure) is made to the underlying collection while it is being iterated over by a
    different thread or even the same thread if the modification is not done through the
    iterator's own remove() method.*/


    /*
        Fail-Safe Iterators:
        Fail-safe iterators do not throw ConcurrentModificationException during structural
        modifications because they operate on a snapshot or a copy of the collection at the time the
        iterator was created. This means that any changes made to the original collection after the iterator
        is created will not be reflected in the iteration.

    * */


    public static void main(String[] args){

        HashMap<Integer,String> hashMap = new HashMap<>();
        hashMap.put(1,"A");
        hashMap.put(2,"B");
        hashMap.put(3,"C");
        hashMap.put(4,"D");
        hashMap.put(5,"D");
        hashMap.put(6,"D");
        //hashMap.put(null,null); // Null allow but in iterator it not work...
        System.out.println("Before: HashMap "+hashMap);

        Iterator<Integer> iterator = hashMap.keySet().iterator();
        while(iterator.hasNext()){

            int i = iterator.next();
            if(i==2){
                hashMap.put(2,"TEST");
                //hashMap.put(5,"F"); This will give an error...

                /*
                    From the output stack trace, it’s clear that the concurrent modification exception is
                    thrown when we call iterator next() function. If you are wondering how Iterator checks for
                    the modification, it’s implementation is present in the AbstractList class, where an int
                    variable modCount is defined. The modCount provides the number of times list size has been
                    changed. The modCount value is used in every next() call to check for any modifications in a
                    function checkForComodification(). Now, comment out the list part and run the program again.
                    You will see that there is no ConcurrentModificationException being thrown now.
                * */
            }
            if(i==4){
                iterator.remove();
            }
        }
        System.out.println("After: HashMap "+hashMap);

        //=====================================================================================
        //Solution through ConcurrentModificationException

        Map<Integer,String> hm = new ConcurrentHashMap<>();
        hm.put(1,"A");
        hm.put(2,"B");
        hm.put(3,"C");
        hm.put(4,"D");
        //hm.put(null,null); null not allow
        System.out.println("Before: ConcurrentHashMap "+hm);
        for(Integer i : hm.keySet()){
            if(i==2)
                hm.put(2,"TEST");
            if(i==3)
                hm.remove(3);
        }
        System.out.println("After: ConcurrentHashMap "+hm);


        //=====================================================================================
        //Solution through HashTable
        Hashtable<Integer,String> hashtable = new Hashtable<Integer,String>();
        hashtable.put(1,"A");
        hashtable.put(2,"B");
        hashtable.put(3,"C");
        hashtable.put(4,"D");
        //ht.put(null,null); null not allow
        System.out.println("Before: Hashtable "+hashtable);
        Iterator<Map.Entry<Integer,String>> iteratorhashtable = hashtable.entrySet().iterator();
        while(iteratorhashtable.hasNext()) {
            int i = iteratorhashtable.next().getKey();
            if (i == 2)
                hashtable.put(2, "TESTTTTT");
            //if(i==3){
            // hashtable.put(5,"TEsTTT");
            // hashtable.remove();
            //}
        }
        System.out.println("After: Hashtable "+hashtable);
    }


/*
    Feature 	Hashtable	ConcurrentHashMap	HashMap
    Allows null key?	No	No	Yes (one)
    Allows null value?	No	No	Yes (multiple)
    Thread-safe?	Yes (synchronized methods)	Yes (bucket-level locking)	No

 */
}
