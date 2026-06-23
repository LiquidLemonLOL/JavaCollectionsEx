package se.lexicon;

import java.util.*;

public class Ex8 {

    static void main() {

        List<Integer> listA = Arrays.asList(1, 2, 3, 4, 5);
        List<Integer> listB = Arrays.asList(3, 4, 5, 6, 7);
        //No need for ordering, HashSet works
        Set<Integer> combinedSet = new HashSet<>();
        combinedSet.addAll(listA);
        combinedSet.addAll(listB);

        IO.println(listA);
        IO.println(listB);
        IO.println(combinedSet);
        IO.println("Set size: " + combinedSet.size());

    }

}
