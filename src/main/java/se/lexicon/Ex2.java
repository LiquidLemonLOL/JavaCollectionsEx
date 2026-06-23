package se.lexicon;

import java.util.HashSet;

public class Ex2 {

    static void main() {
        HashSet<String> cities = new HashSet<>();
        cities.add("Stockholm");
        cities.add("Gothenburg");
        cities.add("Malmö");
        cities.add("Stockholm");
        cities.add("Uppsala");
        cities.add("Gothenburg");
        cities.add("Gothenburg");

        for (String city : cities) {
            IO.println(city);
        }
        IO.println(cities.size());
    }

}
