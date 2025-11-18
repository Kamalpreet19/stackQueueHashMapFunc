/*Problem: Given an array, find all subarrays whose elements sum up to zero.
Hint: Use a hash map to store the cumulative sum and its frequency. If a sum repeats, 
a zero-sum subarray exists */

import java.util.*;
public class FindSubarrays {
    public static List<int[]> findZeroSumSubarrays(int[] a) {

        Map<Integer, List<Integer>> map = new HashMap<>();
        List<int[]> ans = new ArrayList<>();

        int sum = 0;
        map.put(0, new ArrayList<>(Arrays.asList(-1)));

        for (int i = 0; i < a.length; i++) {
            sum += a[i];

            if (map.containsKey(sum)) {
                for (int start : map.get(sum)) {
                    ans.add(new int[]{start + 1, i});
                }
            }

            map.computeIfAbsent(sum, x -> new ArrayList<>()).add(i);
        }

        return ans;
    }


    public static void main(String[] args) {
        int[] a = {1, -1, 2, -2, 3, -3};

        List<int[]> res = findZeroSumSubarrays(a);

        System.out.println("Zero-sum subarrays (start, end):");
        for (int[] p : res) {
            System.out.println(Arrays.toString(p));
        }
    }
}

