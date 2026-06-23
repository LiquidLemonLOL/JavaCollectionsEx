package se.lexicon;

import java.util.*;

public class Ex7 {

    static void main() {

        List<Integer> nums = Arrays.asList(4, 7, 2, 7, 9, 4, 1, 9, 3);
        // Uses LinkedHashSet as this preserves order compared to HashSet
        Set<Integer> setNums = new LinkedHashSet<>(nums);



        IO.println("List: " + nums);
        IO.println("LinkedHashSet: " + setNums);



    }

}
