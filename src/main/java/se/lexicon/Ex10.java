package se.lexicon;

import java.util.*;

public class Ex10 {

    static void main() {

        //FIFO principles, keep order, add should insert at end, remove should pop first -> LinkedList
        //Efficient operations are required and possible with LinkedList + no need for random access into queue
        // and queue should keep duplicates

        String[] people = {"Joe", "James", "Johan", "Johanna", "Jane", "Joel"};

        LinkedList<String> queue = new LinkedList<>(Arrays.asList(people));
        IO.println("Current queue: " + queue);
        //Can use both remove() with no index and removeFirst()
        String removed = queue.removeFirst();
        IO.println("Person let in: " + removed);
        removed = queue.removeFirst();
        IO.println("Person let in: " + removed);
        IO.println("Current queue: " + queue);

    }

}
