package org.example.test.concept.comparablecomparator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class Person {
    String name;
    int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    @Override
    public String toString() {
        return "Person{" + "name='" + name + '\'' + ", age=" + age + '}';
    }
}

public class LambdaComparatorExample {
    public static void main(String[] args) {
        List<Person> people = new ArrayList<>();
        people.add(new Person("Alice", 30));
        people.add(new Person("Bob", 25));
        people.add(new Person("Charlie", 35));
        people.add(new Person("Alice", 28)); // Another Alice

        System.out.println("Original list: " + people);

        // Sort by age in ascending order using a lambda expression
        Collections.sort(people, (p1, p2) -> p1.getAge() - p2.getAge());
        System.out.println("Sorted by age (ascending): " + people);

        // Sort by name (ascending), then by age (descending) for same names
        Collections.sort(people, (p1, p2) -> {
            int nameComparison = p1.getName().compareTo(p2.getName());
            if (nameComparison == 0) {
                // If names are the same, sort by age in descending order
                return p2.getAge() - p1.getAge();
            }
            return nameComparison;
        });
        System.out.println("Sorted by name (asc), then age (desc): " + people);
    }
}