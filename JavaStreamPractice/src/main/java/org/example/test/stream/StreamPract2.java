package org.example.test.stream;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

//record Employee(String nm, Integer age, String Dept, Long Salary){}

class Employee{
    String nm;
    Integer age;
    String Dept;
    Long salary;

    public Employee(String nm, Integer age, String dept, Long salary) {
        this.nm = nm;
        this.age = age;
        Dept = dept;
        this.salary = salary;
    }

    public String getNm() {
        return nm;
    }

    public void setNm(String nm) {
        this.nm = nm;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getDept() {
        return Dept;
    }

    public void setDept(String dept) {
        Dept = dept;
    }

    public Long getSalary() {
        return salary;
    }

    public void setSalary(Long salary) {
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "nm='" + nm + '\'' +
                ", age=" + age +
                ", Dept='" + Dept + '\'' +
                ", salary=" + salary +
                '}';
    }
}

public class StreamPract2 {

    public static void main(String[] args){

        //1: Voval count should 3
        //aeiou
        System.out.println("\n**********************************************");
        String sentence = "apple banana orange elephant lion ";
        Arrays.stream(sentence.split(" "))
                .filter(e->countVoval(e)==3).forEach(System.out::println);

        //2: Find non repeating character in a string
        System.out.println("\n**********************************************");
        String str = "skiwss";
        Character ch = str.chars().mapToObj(e->(char)e)
                .collect(
                        Collectors.groupingBy(e->e, LinkedHashMap::new,
                        Collectors.counting())).entrySet().stream().filter(e->e.getValue()==1).findFirst().get().getKey();

        //>1. for first repeat character..
        System.out.println("<: ** "+ch);

        //Integer list, Min, max, count, sum, average
        System.out.println("\n**********************************************");
        Integer[] intArr = {10,20,30,40,50,60,70,80,90};
        List<Integer> intList = Arrays.asList(intArr);

//        System.out.println("Count: "+intList.stream().count());
//        System.out.println("Max: "+intList.stream().max(Integer::compareTo).get());
//        System.out.println("Min: "+intList.stream().min(Integer::compareTo).get());
//        System.out.println("Average: "+intList.stream().mapToInt(Integer::intValue).average());
//        System.out.println("Sum: "+intList.stream().mapToInt(Integer::intValue).sum());

        IntSummaryStatistics intSummaryStatistics = intList.stream().mapToInt(Integer::intValue).summaryStatistics();
        System.out.println("Count: "+intSummaryStatistics.getCount());
        System.out.println("Max: "+intSummaryStatistics.getMax());
        System.out.println("Min: "+intSummaryStatistics.getMin());
        System.out.println("Average: "+intSummaryStatistics.getAverage());
        System.out.println("Sum: "+intSummaryStatistics.getSum());

        //2: Third highest length
        System.out.println("\n**********************************************");
        String str1 = "A BB CCC DDDD EEEEE FFFFFF"; //DDDD
        Arrays.stream(str1.split(" "))
                .sorted(Comparator.comparingInt(String::length).reversed())
                //(e1,e2)->e2.length-e1.length
                .skip(2)
                .findFirst().ifPresent(System.out::println);

        //3: Return true if array has duplicate
        System.out.println("\n**********************************************");
        Integer[] intArr2 = {10,20,30,-1,-2};
        Set<Integer> numSet = new HashSet<>();
        boolean checkDuplicate = Arrays.stream(intArr2)
                .anyMatch(e->!numSet.add(e));
        System.out.println("Duplicate: "+checkDuplicate);
        // More Preferable way....
        boolean checkDep = Arrays.stream(intArr2).distinct().count()!=intArr2.length;
        System.out.println("checkDep: "+checkDep);

        //4: Print the count of each word in given string
        System.out.println("\n**********************************************");
        String str2 = "A BB CCC DDDD EEEEE FFFFFF GGGGGGG";
        //Arrays.stream(str2.split(" ")).map(ele->ele.length()).collect(Collectors.toList()).forEach(ele->System.out.print(ele));

        String str3 = "A BB CCC A BB CCC";
        Map<String,Long> hm = Arrays.stream(str3.split(""))
                               // .map(ele->(char)ele)
                                .filter(ele->!ele.equals(" "))
                                .collect(Collectors.groupingBy(e->e,Collectors.counting()));
        //hm.forEach((key,val)->System.out.println(key+" "+val));
        Map<Character,Long> hm2 = str3.chars()
                .mapToObj(ele->(char)ele)
                .filter(ele->ele!=' ')
                .collect(Collectors.groupingBy(ele->ele,Collectors.counting()));
        hm2.forEach((key,val)->System.out.println(key+" "+val));

        //Find first odd numbers..
        System.out.println("\n**********************************************");
        List<Integer> intList2 = Arrays.asList(10,20,30,3,1,2,4,5,6);
        intList2.stream().filter(ele->ele%2!=0).findFirst().ifPresent(System.out::println);

        //Find intersection of two list...
        System.out.println("\n**********************************************");
        List<Integer> intList3 = Arrays.asList(1,2,3,4,5,8,9);
        List<Integer> intList4 = Arrays.asList(1,2,3,4,5,6,7);
        /*Set<Integer> uniq = new HashSet<>();
        List<Integer> Comman = Stream.concat(intList4.stream(),intList3.stream())
                .filter(ele->!uniq.add(ele)).collect(Collectors.toList());
        System.out.println("Comman: "+Comman);

        Map<Integer,Long> uniqMap = Stream.concat(intList3.stream(),intList4.stream())
                .collect(Collectors.groupingBy(ele->ele,LinkedHashMap::new,Collectors.counting()));
                //
        uniqMap.keySet().stream().filter(ele->uniqMap.get(ele)==1).collect(Collectors.toList()).forEach(System.out::println);*/


        //==============
        List<Integer> comman = intList3.stream().filter(e->intList4.contains(e))
                                        .toList();
        comman.forEach(System.out::println);

        List<Integer> uniq = Stream.concat(intList3.stream(), intList4.stream())
                .filter(e->!intList3.contains(e) || !intList4.contains(e))
                                        .toList();
        System.out.println("\n**********************************************");
        uniq.forEach(System.out::println);

        //Employee group by age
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

        Map<Integer,List<Employee>> empGroupByAge = empList.stream()
                .collect(Collectors.groupingBy(Employee::getAge,Collectors.toList()));
                //.forEach((k,v)->System.out.println(k+" "+v));
       // empGroupByAge.entrySet().forEach((e->System.out.println(e.getKey()+" ** "+e.getValue())));
        //++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
        //Update IT salary by 10%
        empList.stream()
                .filter(ele->ele.getDept().equals("IT"))
                .forEach(ele->ele.setSalary((long) (ele.getSalary()*1.10)));
        empList.forEach(System.out::println);
        //++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
        System.out.println("Average of age: "+ empList.stream().mapToInt(e->e.getAge()).summaryStatistics().getAverage());

        //Department wise age average
        //++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
        empList.stream()
                .collect(Collectors.groupingBy(Employee::getDept,Collectors.averagingInt(Employee::getAge)))
                        .forEach((k,v)->System.out.println(k+" "+v));

        //Sort by multiple fields
        //++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
        empList.add(new Employee("Pratik",35,"IT",6700000L));
        empList.add(new Employee("Pratik",35,"IT",6500000L));
        empList.add(new Employee("Pratik",36,"IT",7000000L));

        empList.stream()
                .sorted(Comparator.comparing(Employee::getNm)
                        .thenComparing(Employee::getAge)
                        .thenComparing(Employee::getSalary))
                        .forEach(System.out::println);





        //Seprate odd even list Collectors.partitioningBy(e->e%2==0)
        System.out.println("\n**********************************************");
        List<Integer> intList5 = Arrays.asList(10,1,20,3,30,5,40,7,50,9,60);
        Map<Boolean,List<Integer>> numMap = intList5.stream()
                .collect(Collectors.partitioningBy(e->e%2==0));
        numMap.entrySet().forEach((ele)->System.out.println(ele.getKey()+" "+ele.getValue()));

        //count each work length
        String[] strArr = {"Apple", "Banana", "Cat", "Dog", "Elephant"};
        Arrays.stream(strArr)
                .collect(Collectors.toMap(e->e,String::length))
                .forEach((k,v)->System.out.println(k+" *-* "+v));

        //find longest string
        String str4 = "A BB CCC DDDD EEEEE FFFFFF";
        //Second heighest..
        Arrays.stream(str4.split(" "))
                .collect(Collectors.toMap(e->e,String::length))
                .entrySet().stream().sorted((e1,e2)->e2.getValue()-e1.getValue())
                .skip(1)
                .findFirst().ifPresent(ele->System.out.println("Second Longest String: "+ele));


        Optional<String> longestString = Arrays.stream(str4.split(" ")).max(Comparator.comparing(word->word.length()));
        longestString.ifPresent(e->System.out.println("Longest String: "+e));

    }

    public static Long countVoval(String str){
        return str.chars().mapToObj(e->(char)e).filter(e->"aeiouAEIOP".indexOf(e)!=-1).count();
    }

}
