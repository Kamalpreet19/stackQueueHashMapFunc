//Hashmap Problem: Given an array and a target sum, find if there exists a pair of elements whose sum is equal to the target.

import java.util.*;
public class PairWithSum {
    public static boolean hasPair(int[] a, int target) {
        Set<Integer> seen = new HashSet<>();
        for (int x : a) {
            int need = target - x;   
            if (seen.contains(need)) {
                return true;       
            }
            seen.add(x);           
        }
        return false;               
    }
    public static void main(String[] args) {
        int[] a = {2, 7, 11, 15};
        int target = 9;
        System.out.println(hasPair(a, target));
    }
}

