package MasteringAbtractionAndInterfaces.Excercise.Test;

public class MyLinkList implements NodeList{
    ListItem root;

    @Override
    public ListItem getRoot() {
        return root;
    }

    @Override
    public boolean addItem(ListItem item) {
        if (root == null){
            root = item;
            return true;
        }
        ListItem current = root;
        ListItem previous = null;

        while (current != null){
            int comparison = item.compareTo(current);

            if (comparison == 0){
                //it found duplicated value
                return false;
            }
            if (comparison < 0){

            }
        }
        return false;

    }

    @Override
    public boolean removeItem(ListItem item) {
        return false;
    }

    @Override
    public void traverse(ListItem root) {

    }
}
