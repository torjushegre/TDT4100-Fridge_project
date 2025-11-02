package kjøleskap;

public interface Kjøleskap {
    public void addProduct(String product, int value);
    public void removeProduct(String product, int value);
    public int amountProduct(String product);
    public boolean containsProduct(String product);
}