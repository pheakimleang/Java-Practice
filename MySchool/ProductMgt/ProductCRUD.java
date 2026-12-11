package MySchool.ProductMgt;

public interface ProductCRUD {
    void add(int id, String name, double price, int qty);
    void update(int productId, String productName,
                   Double productPrice, int productQty);
    void show(int productId);
    void showAll();
    boolean remove(int productId);
    void removeAll();
    Product findProduct(int productId);
}
