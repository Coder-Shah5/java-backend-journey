package week1.day01.concepts;

// Problem: Given a list of student names with their scores,
// find: 1) highest score  2) students who appeared more than once
// 3) all unique student names

import java.util.*;

public class PracticeProblem {
    public static void main(String[] args) {
        List<String> names = Arrays.asList(
                "Alice", "Bob", "Alice", "Charlie", "Bob", "Alice", "David"
        );
        List<Integer> scores = Arrays.asList(85, 90, 88, 92, 78, 95, 88);

        int max = Collections.max(scores);
        System.out.println("Highest score : "+max);

        Map<String,Integer> freq = new HashMap<>();
        for ( String name : names ) {
            freq.put(name,freq.getOrDefault(name,0)+1);
        }
        System.out.println("students who appeared more than once : ");
        for( Map.Entry<String,Integer> entry : freq.entrySet() ) {
            if(entry.getValue()>1){
                System.out.print(entry.getKey() + " " );
            }
        }
        System.out.println();

        Set<String> unique = new HashSet<>(names);
        System.out.println("Unique stuidents : "+unique);

    }
}
