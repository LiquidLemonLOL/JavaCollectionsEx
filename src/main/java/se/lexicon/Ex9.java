package se.lexicon;

import java.util.*;

public class Ex9 {

    static void main() {

        //Duplicates not allowed -> List not used
        //Only need one value -> student name, no key value pairs needed
        //Order does not matter -> no LinkedHashSet needed

        String[] submissions = {"Joe", "Jane", "James", "Joel", "Jane", "James", "Jeremiah", "Jones", "Johan", "Johannah", "Joe"};

        Set<String> submissionSet = new HashSet<>();

        for (String submission : submissions) {
            //add method returns false if duplicate, which triggers reject message
            boolean added = submissionSet.add(submission);
            if (!added) {
                IO.println("Submission already made - rejected");
            }
        }
        IO.println("Students with submissions: " + submissionSet);
    }

}
