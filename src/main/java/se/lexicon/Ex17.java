package se.lexicon;

import java.util.*;

public class Ex17 {

    static void main() {

        List<String> words = List.of("java", "python", "java", "c++", "python", "java", "ruby", "c++", "python", "ruby", "java");
        HashMap<String, Integer> wordCounts = new HashMap<>();

        for (String word: words){
            wordCounts.put(word, wordCounts.getOrDefault(word, 0) + 1);
        }
        IO.println(wordCounts);

        //Sort map by value, then show only sublist of first three
        List<Map.Entry<String, Integer>> sorted = new ArrayList<>(wordCounts.entrySet());
        //Simple descending sort, b-a = negative means a before b, zero does not change order, positive means b before a
        sorted.sort((a, b) -> b.getValue() - a.getValue());

        //print out first 3 entries with subList
        //edge-case to fix is for example both ruby and c++ is mentioned 2 times but only c++ shows in list
        for (Map.Entry<String, Integer> sortedEntry : sorted.subList(0, 3)){
            IO.println(sortedEntry.getValue() + ": " + sortedEntry.getKey());
        }


    }

}
