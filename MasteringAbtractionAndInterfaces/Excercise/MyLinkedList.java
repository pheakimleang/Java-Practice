package MasteringAbtractionAndInterfaces.Excercise;

public class MyLinkedList implements NodeList{
    private ListItem root;

    public MyLinkedList(ListItem root) {
        this.root = root;
    }

    @Override
    public ListItem getRoot() {
        return root;
    }

    @Override
    public boolean addItem(ListItem item) { //it take item as param

        if (root == null) { //if root not yet have assign item to root directly
            root = item;
            return true; //return true
        }
        //if not then do this

        ListItem current = root; //a ListItem type variable set it value to current root
        ListItem previous = null; // previous = null

        while (current != null) { //this true current now = root

            int comparison = item.compareTo(current); //

            // Duplicate found
            if (comparison == 0) {
                return false;
            }

            // Insert before current
            if (comparison < 0) { // itll be 0 -1 or 1 //if it value < 0 mean -1
                item.setNext(current);
                item.setPrevious(previous);

                current.setPrevious(item);

                if (previous == null) {
                    root = item;
                } else {
                    previous.setNext(item);
                }

                return true;
            }

            previous = current;
            current = current.next();
        }
        //
        // Insert at the end
        previous.setNext(item);
        item.setPrevious(previous);

        return true;
    }

    @Override
    public boolean removeItem(ListItem item) {

        ListItem current = root;

        while (current != null) {

            if (current.compareTo(item) == 0) {

                ListItem previous = current.previous();
                ListItem next = current.next();

                if (previous == null) {
                    root = next;
                } else {
                    previous.setNext(next);
                }

                if (next != null) {
                    next.setPrevious(previous);
                }

                current.setNext(null);
                current.setPrevious(null);

                return true;
            }

            current = current.next();
        }

        return false;
    }

    @Override
    public void traverse(ListItem root) {

        if (root == null) {
            System.out.println("The list is empty");
            return;
        }

        ListItem current = root;

        while (current != null) {
            System.out.println(current.getValue());
            current = current.next();
        }
    }
}
