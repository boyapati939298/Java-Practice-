package LeetCode;

import java.util.*;

public class Solution {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Read array size
        int n = sc.nextInt();

        // Read strings
        String[] arr = new String[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.next();
        }

        // Read k
        int k = sc.nextInt();

        // Step 1: Count frequencies
        Map<String, Integer> map = new HashMap<>();

        for (String s : arr) {
            map.put(s, map.getOrDefault(s, 0) + 1);
        }

        // Step 2: Find kth distinct string
        for (String s : arr) {

            if (map.get(s) == 1) {

                k--;

                if (k == 0) {
                    System.out.println(s);
                    return;
                }
            }
        }

        // No kth distinct string found
        System.out.println(" --- ");
    }
}
