package MasteringAbtractionAndInterfaces.Excercise;

public class SearchTree implements NodeList{
    private ListItem root;

    public SearchTree(ListItem root) {
        this.root = root;
    }

    @Override
    public ListItem getRoot() {
        return root;
    }

    @Override
    public boolean addItem(ListItem item) {

        if (root == null) {
            root = item;
            return true;
        }

        ListItem current = root;

        while (current != null) {

            int comparison = item.compareTo(current);

            // Duplicate found
            if (comparison == 0) {
                return false;
            }

            // Move left
            if (comparison < 0) {

                if (current.previous() == null) {
                    current.setPrevious(item);
                    return true;
                }

                current = current.previous();

            } else {

                // Move right
                if (current.next() == null) {
                    current.setNext(item);
                    return true;
                }

                current = current.next();
            }
        }

        return false;
    }

    @Override
    public boolean removeItem(ListItem item) {

        ListItem current = root;
        ListItem parent = null;

        while (current != null) {

            int comparison = item.compareTo(current);

            if (comparison == 0) {
                performRemoval(current, parent);
                return true;
            }

            parent = current;

            if (comparison < 0) {
                current = current.previous();
            } else {
                current = current.next();
            }
        }

        return false;
    }

    private void performRemoval(ListItem item, ListItem parent) {

        // Case 1: No right child
        if (item.next() == null) {

            if (parent == null) {
                root = item.previous();

            } else if (parent.next() == item) {
                parent.setNext(item.previous());

            } else {
                parent.setPrevious(item.previous());
            }

        }

        // Case 2: No left child
        else if (item.previous() == null) {

            if (parent == null) {
                root = item.next();

            } else if (parent.next() == item) {
                parent.setNext(item.next());

            } else {
                parent.setPrevious(item.next());
            }

        }

        // Case 3: Two children
        else {

            // Find the smallest node in the right subtree
            ListItem successor = item.next();
            ListItem successorParent = item;

            while (successor.previous() != null) {
                successorParent = successor;
                successor = successor.previous();
            }

            // Replace the deleted node's value
            item.setValue(successor.getValue());

            // Remove the successor from its original position
            if (successorParent == item) {
                successorParent.setNext(successor.next());
            } else {
                successorParent.setPrevious(successor.next());
            }
        }
    }

    @Override
    public void traverse(ListItem root) {

        if (root == null) {
            return;
        }

        // Visit left subtree
        traverse(root.previous());

        // Visit current node
        System.out.println(root.getValue());

        // Visit right subtree
        traverse(root.next());
    }
}
