package org.example.test.interview;

import java.util.*;
import java.util.stream.Collectors;

record Emp (int id,String name,String department,Integer salary){}

public class TestDec15 {

    public static void main(String[] args){


        List<Emp> empList = new ArrayList<>();
        empList.add(new Emp(1, "Ram", "IT", 1000));
        empList.add(new Emp(2, "Raj", "IT", 2000));
        empList.add(new Emp(3, "Rakesh", "IT", 3000));

        empList.add(new Emp(6, "Lakahan", "HR", 4000));
        empList.add(new Emp(4, "Vivek", "HR", 5000));
        empList.add(new Emp(5, "Virat", "HR", 6000));

        empList.add(new Emp(7, "Kietan", "Admin", 7000));
        empList.add(new Emp(8, "kiran", "Admin", 8000));
        empList.add(new Emp(9, "Kinjal", "Admin", 9000));


        Map<String , Optional<Emp>> deptHighSala = empList.stream()
                .collect(Collectors.groupingBy(Emp::department,Collectors.maxBy((e1,e2)->e1.salary()- e2.salary())));

        deptHighSala.entrySet().forEach((ele->System.out.println(ele.getKey()+" ** "+ele.getValue().get())));

    }//CSRF : CSRF (Cross-Site Request Forgery)
    //capchure 100 table update insert and delete done by which user
    //compatable and feature compatble
    // minimize start time of spring boot
    // number of api hit spike autorize and unauthorized how to handle
    //

}
