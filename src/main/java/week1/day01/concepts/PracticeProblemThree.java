package week1.day01.concepts;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/*
 1: Reverse a string,
 2: Check palindrome,
 3: Reverse words in a sentence,
 4: Reverse only word order in a sentence
 4: Check anagram
 */
public class PracticeProblemThree {

    public static void main(String[] args) {
        //System.out.println(reversemanual("Hello"));
        //System.out.println(palindrome("heho"));
        System.out.println(revsentence("hello java world"));
        //System.out.println(anagram1("momo","moom"));
    }

    public static String reverse (String s) { //using StringBuilder
        /*
        1.use stringbuilder to reverse
        2.toString return
         */
        return new StringBuilder(s).reverse().toString();
    }

    public static String reversemanual (String s) {
        /*
        1.convert toCharArray
        2.use while loop till left>right or for loop till length/2
        (left = start,right = end)
         */
        char[] words = s.toCharArray();
        int left = 0;
        int right = words.length-1;
        while (left<right) {
            char temp = words[left];
            words[left] = words[right];
            words[right] = temp;
            left++;
            right--;
        }
        return new String(words);
    }

    public static boolean palindrome (String s) {
        /*
        1.use reverse using Stringbuilder
        2.convert to String
        3.compare both equals
         */
        StringBuilder sb = new StringBuilder(s);
        return s.equals(sb.reverse().toString());
    }

    public static String revsentence (String s) {
        /*
        1.split the String to array
        2.for loop from last word to front
        3.create a new string reverse
        4.add reversed words from for loop one by one to the new string
         */
        String revword = new String();
        String[] words = s.split(" ");
        for( int i=words.length-1;i>=0;i-- ) {
           revword+=  reverse(words[i])+" ";
        }
        return revword;
    }

    public static boolean anagram ( String s, String t ) { //using hashmap
       /*
       1.check lengths
       2.create hashmap freq counter of chars
       3.count freq of chars in string 1 by +1
       4.count freq of chars in string 2 by -1
       5.check if all freqs are 0 , if not false
        */
        if(s.length()!=t.length()){
           return false;
       }
       Map<Character,Integer> freq = new HashMap<>();
       for (char a : s.toCharArray()) {
           freq.put(a, freq.getOrDefault(a,0)+1);
       }
       for (char b : t.toCharArray() ) {
           freq.put(b,freq.getOrDefault(b,0)-1);
       }
       for(int i : freq.values()) {
           if(i!=0){
               return false;
           }
       }
      return true;
    }

    public static boolean anagram1 (String s,String t) { //using ASCII
        /*
        1.check lengths of strings
        2.create freq array for s1,s2
        3.count++ for chars by ch-a
        4.compare both arrays
         */
        if(s.length()!=t.length()){
            return false;
        }
        int[] freqa = new int[26];
        int[] freqb = new int[26];
        for( char cha : s.toCharArray() ) {
            freqa[cha-'a']++;
        }
        for ( char chb : t.toCharArray() ) {
            freqb[chb-'a']++;
        }

        return Arrays.equals(freqa,freqb);
    }

}
