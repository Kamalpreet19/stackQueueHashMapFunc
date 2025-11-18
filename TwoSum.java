//Hashmap Two Sum Problem: Given an array and a target sum, find two indices such that their values add up to the target.

import java.util.*;
public class TwoSum{
    public static int[] twoSum(int[] a, int target) {
        Map<Integer, Integer> map = new HashMap<>();  
        for (int i = 0; i < a.length; i++) {
            int need = target - a[i];                

            if (map.containsKey(need)) {
                return new int[] { map.get(need), i }; 
            }

            map.put(a[i], i);                      
        }
        return new int[] {-1, -1};                   
    }

    public static void main(String[] args) {
        int[] a = {2, 7, 11, 15};
        int target = 9;
        int[] result = twoSum(a, target);
        System.out.println(Arrays.toString(result)); 
    }
}
