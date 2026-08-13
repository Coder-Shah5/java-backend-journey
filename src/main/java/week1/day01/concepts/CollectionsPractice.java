package week1.day01.concepts;

import java.lang.reflect.Array;
import java.util.*;

/**
 * Day 1 - Java Collections Practice
 * Topics: ArrayList, HashMap, HashSet ,LinkedList as Queue
 * Date:08/06/2026
 */
public class CollectionsPractice {
    public static void main(String[] args) {

        // --- Arraylist ---
        List<String> fruits = new ArrayList<>();
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Orange");
        System.out.println("Number of fruits present are : " + fruits.size());

        System.out.println("Initial fruits are : ");
        for(String fruit: fruits)  {
            System.out.println(fruit);
        }

        fruits.remove("Apple");

        System.out.println("Contains Banana ? " + fruits.contains("Banana"));

        fruits.set(0,"Jackfruit");

        System.out.println("No fruits currently ? " + fruits.isEmpty());

        System.out.println("Final fruits are : ");
        for(String fruit: fruits)  {
            System.out.println(fruit);
        }

        //  ---HashSet---  All commands are similar to ArrayList
        Set<Integer> nums = new HashSet<>(); //create

        //Removing dups using Hashset
        List<Integer> dupnums = Arrays.asList(1,2,3,4,4,4,5,5,6,7,7,7,7);
        nums = new HashSet<>(dupnums);
        System.out.println("Unique List : " + nums);

        //Common elements using HashSet
        Set<Integer> A = new HashSet<>(Arrays.asList(1,2,3,4));
        Set<Integer> B = new HashSet<>(Arrays.asList(3,4,5,6));
        A.retainAll(B); //Keeps only common elements
        System.out.println(A+ " are the common elements");

        //   --- HashMap ---
        Map<String,Integer> score = new HashMap<>();
        score.put("a",100);
        score.put("b",0);
        score.put("c",50);
        score.put("d",99);
        score.put("e",90);

        System.out.println(score.get("a"));
        System.out.println(score.size());
        score.remove("d");

        System.out.println(score.get("g"));
        System.out.println(score.getOrDefault("g",1)); //value for g if not present

        System.out.println("HashMap data : ");
        for (Map.Entry<String,Integer> entry : score.entrySet()) {
            System.out.println(entry.getKey() + "=" + entry.getValue()); //print key values
        }

        System.out.println("Keys data : ");
        for (String key : score.keySet()) {
            System.out.println(key);
        }

        System.out.println("Values data : ");
        for (Integer value : score.values()) {
            System.out.println(value);
        }

        //Use Queue interface, LinkedList as implementation
        Queue<String> queue = new LinkedList<>();
        queue.offer("first");  //Add to back of queue
        queue.offer("second");
        queue.offer("third");

        System.out.println(queue.peek()); //see front without removing

        System.out.println(queue.poll()); //remove from front,first
        System.out.println(queue.poll()); //second

        System.out.println(queue.size());

    }

}
