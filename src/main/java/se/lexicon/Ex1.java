package se.lexicon;


import java.util.ArrayList;

public class Ex1 {
    static void main() {

        ArrayList<String> names = new ArrayList<>();
        names.add("John");
        names.add("Jane");
        names.add("Joe");
        names.add("Julie");
        names.add("Jack");
        names.remove("Joe");
        for (String name : names) {
            IO.println(name);
        }
        }
}
