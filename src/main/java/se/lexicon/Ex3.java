package se.lexicon;

import java.util.HashMap;

public class Ex3 {

    static void main() {

        HashMap<String, String> phoneBook = new HashMap<>();
        phoneBook.put("Joe", "+46 706 112233");
        phoneBook.put("Jane", "+46 706 445566");
        phoneBook.put("Jack", "+46 706 778899");
        phoneBook.put("James", "+46 706 123456");

        String search = IO.readln("Enter a name to search for: ");
        String searchNumber = phoneBook.get(search);
        if (searchNumber != null) {
            IO.println(search + " phone number: " + searchNumber);
        } else {
            IO.println("No contact named " + search + " found.");
        }

    }

}
