package se.lexicon;

import java.util.*;

public class Ex15 {

    static void main() {

        //very famous leetcode problem, you can use both a Set or a Map to fix the time complexity. Map is used if the
        //index is needed to be known

        List<Integer> nums = List.of(2, 7, 11, 15, 4, 6);
        int target = 13;

        //HashSet approach
        HashSet<Integer> numSet = new HashSet<>();

        IO.println("HashSet approach: ");
        for (int num : nums) {
            //value needed to reach target from index value
            int comp = target - num;
            if (numSet.contains(comp)) {
                IO.println(comp + " + " + num + " = " + target);
                // break can be added here to exit, or search for more combinations that add up to target
            }
            //if target cant be reached, add num into set
            numSet.add(num);
        }

        //HashMap approach

        HashMap<Integer, Integer> numMap = new HashMap<>();

        IO.println("HashMap approach: ");
        for (int num : nums) {
            int comp = target - num;
            if (numMap.containsKey(comp)) {
                IO.println(comp + " + " + num + " = " + target);
            }
            //if Map does not contain value needed, add value and its index into map
            numMap.put(num, num);
        }


    }

}
