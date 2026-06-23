package se.lexicon;

import java.util.*;

public class Ex6 {

    static void main() {

        String[] words = {"apple", "banana", "apple", "orange", "banana", "apple", "grape", "orange"};

        // TreeMap already sorts alphabetically by keys
        Map<String, Integer> counts = new TreeMap<>();
        for (String word : words) {
            // inserts word and increments count by 1 if already in map, otherwise starts a new one at 1
            counts.put(word, counts.getOrDefault(word, 0) + 1);
        }

        //simply prints out each key value pair
        for (Map.Entry<String, Integer> entry : counts.entrySet()) {
            IO.println(entry.getKey() + ": " + entry.getValue());
        }

    }

}
