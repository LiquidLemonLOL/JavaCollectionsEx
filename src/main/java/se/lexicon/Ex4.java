package se.lexicon;

import java.util.Arrays;
import java.util.List;

public class Ex4 {

    static void main () {

        List<Integer> nums = Arrays.asList(14, 3, 78, 45, 22, 91, 7, 56);

        int maxValue = -1;
        for (Integer num : nums) {
            if (num > maxValue) {
                maxValue = num;
            }
        }
        IO.println(maxValue);
    }

}
