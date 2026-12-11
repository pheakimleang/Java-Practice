package MasteringAbtractionAndInterfaces.Excercise;

public class Node extends ListItem{

    public Node (Object obj){
        super(obj);
    }

    @Override
    ListItem next() {
        return rightLink;
    }

    @Override
    ListItem setNext(ListItem Item) {
        this.rightLink = Item;
        return rightLink;
    }

    @Override
    ListItem previous() {
        return leftLink;
    }

    @Override
    ListItem setPrevious(ListItem Item) {
        this.leftLink = Item;
        return leftLink;
    }

    @Override
    @SuppressWarnings("unchecked")
    int compareTo(ListItem item) {
        Comparable<Object> currentValue = (Comparable<Object>) this.value;
        return currentValue.compareTo(item.getValue());
    }


}
