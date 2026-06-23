package se.lexicon;

import java.util.HashMap;
import java.util.*;

public class Ex13 {

    static void main() {

        //Duplicates needed, Set not used
        //name key, count value -> Map
        //Only print highest value ->

        List<String> words = List.of("cat", "dog", "cat", "bird", "dog", "cat", "fish", "dog", "dog");
        HashMap<String, Integer> wordCounts = new HashMap<>();

        for (String word: words){
            wordCounts.put(word, wordCounts.getOrDefault(word, 0) + 1);
        }
        IO.println(wordCounts);


        //2 methods of getting the max key value pair

        /*
        Map.Entry<String, Integer> maxEntry = null;
        for (Map.Entry<String, Integer> entry : wordCounts.entrySet()) {
            if (maxEntry == null || entry.getValue() > maxEntry.getValue()) {
                maxEntry = entry;
            }
        }
        */

        //Cleaner in my opinion
        Map.Entry<String, Integer> maxEntry2 = Collections.max(wordCounts.entrySet(), Map.Entry.comparingByValue());

        /*
        IO.println(maxEntry.getKey());
        IO.println(maxEntry.getValue());
        */

        IO.println("Most frequent word: " + maxEntry2.getKey() + ", found " + maxEntry2.getValue() + " times.");


    }

}
