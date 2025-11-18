//Hashmap Problem: Given an unsorted array, find the length of the longest consecutive elements sequence.

import java.util.*;
public class LongestConsecutiveSeq {
    public static int longestConsecutive(int[] a) {
        Set<Integer> set = new HashSet<>();
        for (int x : a) {
            set.add(x);          
        }
        int longest = 0;
        for (int x : a) {
            if (!set.contains(x - 1)) {
                int len = 1;
                int next = x + 1;
                while (set.contains(next)) {
                    len++;
                    next++;
                }
                longest = Math.max(longest, len);
            }
        }
        return longest;
    }
    public static void main(String[] args) {
        int[] a = {100, 4, 200, 1, 3, 2};
        System.out.println(longestConsecutive(a));   
    }
}