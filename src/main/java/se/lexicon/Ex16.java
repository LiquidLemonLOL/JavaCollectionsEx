package se.lexicon;

import java.util.*;

public class Ex16 {

    static void main() {

        //Depending on interpretation of unique, I would guess this means that expected value is 34 and not 78
        List<Integer> nums = new ArrayList<>(List.of(34, 78, 23, 78, 91, 56, 91, 12));
        HashMap<Integer, Integer> uniqueMap = new HashMap<>();
        //frequency map
        for (int num : nums) {
            uniqueMap.put(num, uniqueMap.getOrDefault(num, 0) + 1);
        }
        //Remove values that occur more than once, i.e has value over 1 in frequency map
        nums.removeIf(n -> uniqueMap.get(n) > 1);
        int largest = -1;
        int secondLargest = -1;

        for (int num : nums) {

            if (num > largest) {
                secondLargest = largest;
                largest = num;
            }
            else if (num > secondLargest && num < largest) {
                secondLargest = num;
            }
        }
        IO.println(secondLargest);
    }

}
