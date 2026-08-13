package week1.day01.leetcode;

/*
Problem: Two sum
Difficulty: Easy
Pattern: Hashmap
Time: O(n) | space : o(n)
Link: https://leetcode.com/problems/two-sum/description/
 */


import java.util.HashMap;
import java.util.Map;

public class TwoSum {
    /*
    1.Create a hashmap to store int
    2.forloop through nums
    3.check need = target - num[i]
    4.if need is in hashmap, return i,value
    5.if not then add i to value and num[i] to key of hashmap
    6.add return
    */
    public static void main(String[] args){
        int[] nums ={2,7,11,15};
        int target = 9;
        Map<Integer,Integer> freq = new HashMap<>();
        for(int i =0;i<nums.length;i++){
            int need = target - nums[i];
            if(freq.containsKey(need)){
                System.out.println("["+freq.get(need)+","+i+"]");
                return;
            }
            freq.put(nums[i],i);
        }
      System.out.println("nill");
    }
}
