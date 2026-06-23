package se.lexicon;

import java.util.*;
import java.util.stream.Collectors;

public class Ex12 {

    static void main() {

        //Each group linked by its starting char -> char key, names value -> Map
        //Group by -> collectors has functionality for grouping by

        List<String> names = List.of("Alice", "Bob", "Anna", "Charlie", "Brian", "Amanda", "Carl");

        //Stream takes input from collections/arrays, collect returns the result which here is grouping by the char at first index
        Map<Character, List<String>> groupedNames = names.stream()
                .collect(Collectors.groupingBy(name -> name.charAt(0)));

        //for each Group, prints the starting char and collected names for that char
        groupedNames.forEach((startChar, charGroup) ->
                IO.println(startChar + ": " + charGroup));
    }

}
