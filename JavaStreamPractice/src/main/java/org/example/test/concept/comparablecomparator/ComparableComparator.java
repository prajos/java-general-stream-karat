package org.example.test.concept.comparablecomparator;

import java.util.*;

record Employee(String nm,
Integer age,
Long salary,
String dept){}


public class ComparableComparator {

    public static void main(String args[]){

        List<Employee> employeeList = new ArrayList<>();
        employeeList.add(new Employee("Pratik",34,300000L,"IT"));
        employeeList.add(new Employee("Karan",30,300000L,"IT"));
        employeeList.add(new Employee("Karan",40,200000L,"HR"));
        employeeList.add(new Employee("Amer",24,300000L,"IT"));
        employeeList.add(new Employee("Bala",44,300000L,"IT"));
        employeeList.add(new Employee("Bala",40,200000L,"HR"));
        employeeList.add(new Employee("Virat",54,300000L,"IT"));
        employeeList.add(new Employee("Viki",24,300000L,"IT"));

        //Compare by name and then descending age
        employeeList.stream().sorted(Comparator.comparing(Employee::nm).thenComparing((e1,e2)->e2.age()-e1.age())).forEach(System.out::println);





        TreeSet<Employee> empTreeSet = new TreeSet<Employee>(Comparator.comparing(Employee::nm).thenComparing(Employee::age));
        empTreeSet.add(new Employee("Pratik",34,300000L,"IT"));
        empTreeSet.add(new Employee("Karan",30,300000L,"IT"));
        empTreeSet.add(new Employee("Karan",40,200000L,"HR"));
        empTreeSet.add(new Employee("Amer",24,300000L,"IT"));
        empTreeSet.add(new Employee("Bala",44,300000L,"IT"));
        empTreeSet.add(new Employee("Bala",40,200000L,"HR"));
        empTreeSet.add(new Employee("Virat",54,300000L,"IT"));
        empTreeSet.add(new Employee("Viki",24,300000L,"IT"));

       // empTreeSet.forEach(System.out::println);


    }

}
