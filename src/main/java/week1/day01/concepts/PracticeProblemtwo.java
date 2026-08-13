package week1.day01.concepts;

/*
write a word frequency counter using HashMap,
remove duplicates from a list using HashSet
*/

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class PracticeProblemtwo {
    public static void main(String[] args) {
        /*
        1.create freq hashmap
        2.split the sentence and iterate in for loop
        3.count freq +1 by words
        4.print key and values
         */
        String sentence = "hello hello am I audible I repeat am I audible over over" ;
        Map<String,Integer> freq = new HashMap<>();
        for(String word : sentence.split(" ")) {
            freq.put(word,freq.getOrDefault(word,0)+1);
        }
        System.out.println("Word frequency : ");
        for(Map.Entry<String,Integer> entry : freq.entrySet()) {
            System.out.println(entry.getKey()+" : "+entry.getValue());
        }

        Set<String> nodups = new HashSet<>(freq.keySet());
        System.out.print("sentence without repeating words : "+nodups);
    }
}
