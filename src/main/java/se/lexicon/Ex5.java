package se.lexicon;

import java.util.ArrayList;

public class Ex5 {

    static void main() {

        int count = 0;
        ArrayList<String> names = new ArrayList<>();
        names.add("Anna");
        names.add("Bob");
        names.add("Alice");
        names.add("Charlie");
        names.add("Amanda");
        names.add("David");
        names.add("Amy");
        names.add("Brian");

        String searchLetter = IO.readln("Enter a letter: ").toUpperCase();

        for (String name : names) {
            if (name.charAt(0) == searchLetter.charAt(0)) {
                count++;
            }
        }
        IO.println(count + " names in the list starts with " + searchLetter);

    }

}
