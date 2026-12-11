package MySchool.ProductMgt;

public abstract class Product {
    private final int productId;
    private String productName;
    private double productPrice;
    private int productQty;

    public Product(int productId, String productName, double productPrice, int productQty) {
        this.productId = productId;
        this.productName = productName;
        this.productPrice = productPrice;
        this.productQty = productQty;
    }

    @Override
    public String toString() {
        return String.format(
                "ID: %04d%n" + "NAME: %s%n" +
                "PRICE: $%.2f%n" +
                "QUANTITY: %d%n" +
                "AMOUNT: $%.2f", productId, productName,
                productPrice, productQty, getAmount());
    }

    public double getAmount() {
        return getProductPrice() * getProductQty();
    }

    public int getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public double getProductPrice() {
        return productPrice;
    }

    public int getProductQty() {
        return productQty;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public void setProductPrice(double productPrice) {
        this.productPrice = productPrice;
    }

    public void setProductQty(int productQty) {
        this.productQty = productQty;
    }
}
