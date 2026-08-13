package week1.day01.leetcode;

/*
Problem: Valid Anagram
Difficulty: Easy
Pattern: Frequency counting
Time: O(n) | space : o(1)
Link: https://leetcode.com/problems/valid-anagram/description/
 */

public class ValidAnagram {
 /*
 1.Check length of both stirngs
 2.freq arr[26] to count freq of chars
 3.loop through s and count++ for chars
 4.loop through t and count-- for chars
 5.loop arr and check if any num!=0;
  */
    public static void main(String[] args){
        String s = "anagram";
        String t = "nagaram";
        if(s.length()!=t.length()){
            System.out.println("false");
            return;
        }
        int[] freq = new int[26];
        char[]words = s.toCharArray();
        char[]wordt = t.toCharArray();
        for(char ws : words){
           freq[ws-'a']++;
        }
        for(char wt : wordt){
            freq[wt-'a']--;
        }
       for(int i : freq) {
           if (i!=0) {
               System.out.println("false");
               return;
           }
       }
       System.out.println("true");
       return;
    }
}
