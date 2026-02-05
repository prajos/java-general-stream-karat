package org.example.test.program.karat;

import java.util.*;
import java.util.HashMap;

record  Enrollment(String userId, String cource){}

/*enrollments1 = [
        ["58", "Linear Algebra"],
        ["94", "Art History"],
        ["94", "Operating Systems"],
        ["17", "Software Design"],
        ["58", "Mechanics"],
        ["58", "Economics"],
        ["17", "Linear Algebra"],
        ["17", "Political Science"],
        ["94", "Economics"],
        ["25", "Economics"],
        ["58", "Software Design"],
        ]

Sample Output (pseudocode, in any order):

find_pairs(enrollments1) =>
{
"58,17": ["Software Design", "Linear Algebra"]
"58,94": ["Economics"]
"58,25": ["Economics"]
"94,25": ["Economics"]
"17,94": []
"17,25": []
}


        */

public class MapUserIdCource {

    public static void main(String[] args){

        Enrollment[] arrEnrol = {
                new Enrollment("58","Linear Algebra"),
                new Enrollment("94", "Art History"),
                new Enrollment("94", "Operating Systems"),
                new Enrollment("17", "Software Design"),
                new Enrollment("58", "Mechanics"),
                new Enrollment("58", "Economics"),
                new Enrollment("17", "Linear Algebra"),
                new Enrollment("17", "Political Science"),
                new Enrollment("94", "Economics"),
                new Enrollment("25", "Economics"),
                new Enrollment("58", "Software Design")
                        };

        find_pairs(arrEnrol);

    }

    public static Map<String,List<String>> find_pairs(Enrollment[] arrEnro){

        // 1. Group courses by student ID
        Map<String, Set<String>> studentCourses = new HashMap<>();
        for (Enrollment enrollment : arrEnro) {

            //This is optimise
           // studentCourses.computeIfAbsent(enrollment.userId(), k -> new HashSet<>())
                 //   .add(enrollment.cource());

                Set<String> courceSet = studentCourses.getOrDefault(enrollment.userId(),new HashSet<>());
                courceSet.add(enrollment.cource());
                studentCourses.put(enrollment.userId(),courceSet);

        }

        // 2. Get all unique student IDs and sort them for consistent pairing
        List<String> studentIds = new ArrayList<>(studentCourses.keySet());
        Collections.sort(studentIds);

        Map<String, List<String>> sharedCoursesMap = new HashMap<>();

        // 3. Iterate through all unique pairs of students
        for (int i = 0; i < studentIds.size(); i++) {
            for (int j = i + 1; j < studentIds.size(); j++) {
                String student1 = studentIds.get(i);
                String student2 = studentIds.get(j);

                // Get their course sets (make copies to avoid modifying original)
                Set<String> courses1 = new HashSet<>(studentCourses.get(student1));
                Set<String> courses2 = new HashSet<>(studentCourses.get(student2));

                // Find intersection (courses both take)
                courses1.retainAll(courses2); // Modifies courses1 to only contain common elements

                // Format key as "ID1,ID2" (sorted for consistency)
                String key = student1 + "," + student2;

                // Add to result map, convert set to sorted list for predictable output
                List<String> sharedCourses = new ArrayList<>(courses1);
                Collections.sort(sharedCourses);
                sharedCoursesMap.put(key, sharedCourses);
            }
        }

        sharedCoursesMap.forEach((k,v)->System.out.println(k+" - "+v));

        return sharedCoursesMap;

    }

}
