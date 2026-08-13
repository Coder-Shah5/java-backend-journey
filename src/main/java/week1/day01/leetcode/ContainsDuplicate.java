package week1.day01.leetcode;

import java.util.HashSet;
import java.util.Set;

/*
Problem: Contains Duplicate
Difficulty: Easy
Pattern: Hashset,seen elements
Time: O(n) | space : o(n)
Link: https://leetcode.com/problems/contains-duplicate/description/
 */


public class ContainsDuplicate {
  /*
  1.Take length of the arr
  2.create new hashset and add nums from arr using for
  3.take size of hashset
  4.check if length of arr = size of hashset
   */
    public static void main() {
       int[] nums = {1,2,3,1};
       int l1= nums.length;
       Set<Integer> arr = new HashSet<>();
       for(int i : nums){
           arr.add(i);
       }
       int l2 = arr.size();
       if(l1!=l2){
           System.out.println("false");
           }
       else{
           System.out.println("true");
       }
       return;
    }
}
