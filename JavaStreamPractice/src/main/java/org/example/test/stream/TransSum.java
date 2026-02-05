package org.example.test.stream;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

record Transaction (String date,double amount){

}

public class TransSum {

    public static void main(String[] args){

        List<Transaction> tranList = new ArrayList<Transaction>();
        tranList.add(new Transaction("2025-12-07",400));
        tranList.add(new Transaction("2025-12-07",400));
        tranList.add(new Transaction("2025-11-07",300));
        tranList.add(new Transaction("2025-11-07",300));

        Map<String,Double> dailySum = tranList
                .stream()
                .collect(Collectors.groupingBy(Transaction::date,Collectors.summingDouble(Transaction::amount)));

        dailySum.forEach((date,sum)->System.out.println("Date: "+date+", Sum: "+sum));


        //Sum of positive numbers..
        Integer[] arr = {10,20,30,-5,-6,-7,0,30,20,10};
        int ans  = Stream.of(arr).filter(e->e>0)
                .mapToInt(Integer::intValue)
                .sum();
        System.out.println("\n\n\n<: "+ans);

        ////// IMP
        //update salary of only IT employee..
        System.out.println("\n**********************************************");
        List<Employee> empList = new ArrayList<>();
        empList.add(new Employee("Pratik",34,"IT",5000000L));
        empList.add(new Employee("Ram",35,"IT",2000000L));
        empList.add(new Employee("Bala",24,"HR",1000000L));
        empList.add(new Employee("Ajay",25,"HR",1000000L));
        empList.add(new Employee("Ritu",24,"MR",3000000L));
        empList.add(new Employee("Raj",25,"MR",2000000L));
        empList.add(new Employee("Karan",34,"OR",4000000L));
        empList.add(new Employee("Sanjay",35,"OR",3000000L));
        empList.stream().filter(emp->emp.getDept().equals("IT")).forEach(emp->emp.setSalary((long) (emp.getSalary()*1.10)));
        empList.forEach(System.out::println);



        ///IMP
        //Dapartmet Employee
        System.out.println("\n**********************************************");
        Map<String,List<Employee>> depEmployee = empList
                                                    .stream()
                                                    .collect(Collectors.groupingBy(Employee::getDept,Collectors.toList()));
        depEmployee.forEach((key,val)->System.out.println(key+" "+val));

        ///IMP
        //Average of each department.
        Map<String,Double> deptAvgSalary =
                empList.stream()
                .collect(Collectors.groupingBy(Employee::getDept,Collectors.averagingLong(Employee::getSalary)));
                deptAvgSalary.forEach((key,value)->System.out.println(key+" *** "+value));

        //Second heighest salary+++
        empList.stream()
                .collect(Collectors.groupingBy(Employee::getDept,Collectors.averagingLong(Employee::getSalary)))
                .entrySet().stream()
                .sorted((e1,e2)-> (int) (e2.getValue()- e1.getValue())).skip(1)
                .findFirst().ifPresent((entry)->System.out.println(entry.getKey()+" "+entry.getValue())); // Sort in descending order of value





    }


}
