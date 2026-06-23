package se.lexicon;

import java.util.*;

public class Ex14 {

    static void main() {

        //Explicit approach, also trying out retainAll
        List<Integer> list1 = List.of(1, 3, 5, 7, 9, 11);
        List<Integer> list2 = List.of(3, 6, 9, 12, 15);


        //retainAll() approach
        Set<Integer> retainNums = new HashSet<>(list1);
        //retain all nums in set that are also in list 2
        retainNums.retainAll(list2);
        IO.println("Result with retainsAll(): " + retainNums);

        //contains() approach
        Set<Integer> set1 = new HashSet<>(list1);
        Set<Integer> containsNums = new HashSet<>();

        for (int num : list2) {
            if (set1.contains(num)) {
                containsNums.add(num);
            }
        }

        IO.println("Result with contains() loop: " + containsNums);



    }

}
