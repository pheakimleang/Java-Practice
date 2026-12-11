package MasteringAbtractionAndInterfaces.Excercise;

public class Main {
    public static void main(String[] args) {

        // =========================
        // TEST LINKED LIST
        // =========================

        System.out.println("LINKED LIST");

        MyLinkedList linkedList = new MyLinkedList(null);

        linkedList.addItem(new Node("Darwin"));
        linkedList.addItem(new Node("Brisbane"));
        linkedList.addItem(new Node("Perth"));
        linkedList.addItem(new Node("Melbourne"));
        linkedList.addItem(new Node("Adelaide"));

        linkedList.traverse(linkedList.getRoot());

        System.out.println("Remove Brisbane:");

        linkedList.removeItem(new Node("Brisbane"));

        linkedList.traverse(linkedList.getRoot());


        // =========================
        // TEST BINARY SEARCH TREE
        // =========================

        System.out.println("\nBINARY SEARCH TREE");

        SearchTree tree = new SearchTree(null);

        tree.addItem(new Node("Darwin"));
        tree.addItem(new Node("Brisbane"));
        tree.addItem(new Node("Perth"));
        tree.addItem(new Node("Melbourne"));
        tree.addItem(new Node("Adelaide"));

        tree.traverse(tree.getRoot());

        System.out.println("Remove Darwin:");

        tree.removeItem(new Node("Darwin"));

        tree.traverse(tree.getRoot());
    }
}
