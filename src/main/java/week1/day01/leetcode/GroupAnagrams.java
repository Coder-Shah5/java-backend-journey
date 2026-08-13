package week1.day01.leetcode;

/*
Problem: Group Anagrams
Difficulty: Medium
Pattern: Hashmap
Time: O(n * k log k) | space : O(nk)
Link: https://leetcode.com/problems/group-anagrams/description/
 */


import java.util.*;

public class GroupAnagrams {
    /*
    1.Create a hashmap<String,List<String>
    .key will be sorted version of string, value will be og/unsorted
    2.Loop through the array using for
    3.change string to chararray
    4.sort arr
    5.change to string
    6.check if present in hashmapv, if not add suing computeifabsent
    7.print all values
     */
    public static void main() {
        String[] strs = {"eat","tea","tan","ate","nat","bat"};
        Map<String, List<String>> freq = new HashMap<>();
        for(String words : strs){
            char[]arr = words.toCharArray();
            Arrays.sort(arr);
            String key = new String(arr);
            freq.computeIfAbsent(key, k->new ArrayList<>());
            freq.get(key).add(words);
        }
        System.out.println(new ArrayList<>(freq.values()));
        return;
    }
}
