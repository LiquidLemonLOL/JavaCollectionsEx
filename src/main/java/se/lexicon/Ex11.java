package se.lexicon;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

public class Ex11 {

    static void main() {

        //Key value pairs, student - grade, searched up through key -> HashMap
        //Ordered by value, TreeMap only sorts by key, stream used
        //Very forced way could be to use two lists, mirror the names list with sorted grades list, then print the same indexes,
        //but not efficient.

        HashMap<String, Integer> grades = new HashMap<>();
        grades.put("Joe", 90);
        grades.put("John", 80);
        grades.put("James", 64);
        grades.put("Johan", 96);
        grades.put("Joey", 35);
        grades.put("Johanna", 45);
        grades.put("Jane", 98);

        getGrade(grades, "Joey");
        getGrade(grades, "John");
        getGrade(grades, "falseuser");


        printSortedByGrades(grades);


    }

    static void getGrade(Map<String, Integer> grades, String name) {
        //if no grade can be found, return -1
        IO.println("Grade for " + name + ": " + grades.getOrDefault(name, -1));
    }

    static void printSortedByGrades(Map<String, Integer> grades) {
        //wordy but correct way to sort Map by values, sorts by value then print for each pair its key and value, one line per pair
        grades.entrySet().stream().sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
                .forEach(e -> IO.println(e.getKey() + ": " + e.getValue()));
    }


}
