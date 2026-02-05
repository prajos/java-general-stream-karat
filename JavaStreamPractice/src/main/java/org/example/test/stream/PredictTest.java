package org.example.test.stream;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Predicate;

record Student(int id, String name, int marks, int age){}

public class PredictTest {

    public static void main(String[] args){




        List<Student> studentList = new ArrayList<>();
        studentList.add(new Student(1,"Pratik", 80,25));
        studentList.add(new Student(1,"Ram", 90,15));
        studentList.add(new Student(1,"Raj", 70,35));
        studentList.add(new Student(1,"Virat", 60,15));
        studentList.add(new Student(1,"Viki", 75,25));
        studentList.add(new Student(1,"Karan", 85,35));
        studentList.add(new Student(1,"Kishan", 65,25));


        studentList = Collections.unmodifiableList(studentList);

        studentList.add(new Student(1,"Kirit...", 80,25));

        //marks more then 70 less then 90
        Predicate<Student> moreThen70 = student->student.marks()>70;
        Predicate<Student> lessThen90 = student->student.marks()<90;
        Predicate<Student> combine = moreThen70.and(lessThen90);

        List<Student> answer = studentList.stream().filter(combine).toList();
        answer.forEach(System.out::println);


    }

}
