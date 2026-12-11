package MasteringArray.Iterator;

import java.util.ArrayList;
import java.util.Iterator;

public class IteratorSyntax {
    static void main(String[] args) {
        ArrayList<String> names = new ArrayList<>();

        names.add("nana");
        names.add("leang");
        names.add("mean");

        Iterator<String> nameIterator = names.iterator();
        while (nameIterator.hasNext()){ //if this is true it will keep looping until false
            System.out.println(nameIterator.next());
        }
    }
}
