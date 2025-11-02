package kjøleskap;

import java.util.Map;
import java.util.HashMap;

public class MatKjøleskap implements Kjøleskap{
    
    private Map<String,Integer> matvarer;

    public MatKjøleskap(){
        this.matvarer = new HashMap<>();
    }
    
    public void addProduct(String product, int value){
        if (value <= 0){
            throw new IllegalArgumentException("Kan ikke legge til en negativ verdi eller 0 for et produkt");
        }
        if (product == null || product.trim().isEmpty()){
            throw new IllegalArgumentException("Produktnavn kan ikke være null eller tomt.");
        }
        matvarer.put(product, this.amountProduct(product)+value);
    }
    
    public void removeProduct(String product, int value){
        if (value <= 0){
            throw new IllegalArgumentException("Kan ikke fjerne en negativ eller 0 verdi fra et produkt.");
        }
        if (product == null || product.trim().isEmpty()){
            throw new IllegalArgumentException("Produktnavn kan ikke være null eller tomt.");
        }
        if (!matvarer.containsKey(product)){
            throw new IllegalArgumentException("Produktet finnes ikke i kjøleskapet");
        }
        int currentAmount = this.amountProduct(product);
        if (currentAmount < value) {
            throw new IllegalArgumentException("Ikke nok av produktet til å fjerne den angitte mengden.");
        }
        
        int newAmount = currentAmount - value;
        if (newAmount == 0) {
            matvarer.remove(product);
        } else {
            matvarer.put(product, newAmount);
        }
    }
    
    public int amountProduct(String product){
        if (product == null || product.trim().isEmpty()){
            throw new IllegalArgumentException("Produktnavn kan ikke være null eller tomt.");
        }
        return matvarer.getOrDefault(product,0);
    }
    
    public boolean containsProduct(String product){
        if (product == null || product.trim().isEmpty()){
            throw new IllegalArgumentException("Produktnavn kan ikke være null eller tomt.");
        }
        return matvarer.containsKey(product);
    }
    
    public String getFridgeContents() {
        if (matvarer.isEmpty()) {
            return "Kjøleskapet er tomt";
        }
        StringBuilder contents = new StringBuilder("Kjøleskap innhold:\n");
        for (Map.Entry<String, Integer> entry : matvarer.entrySet()) {
            contents.append(entry.getKey()).append(": ").append(entry.getValue()).append("\n");
        }
        return contents.toString();
    }

    public int totalProducts(){
        return matvarer.size();
    }

    public void cleanKjøleskap(){
        matvarer.clear();
    }

    public Map<String, Integer> getMatvarer() {
        return matvarer;
    }
    
}