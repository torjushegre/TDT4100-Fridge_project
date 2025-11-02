package kjøleskap;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class KjøleskapProjectController {

    @FXML
    private TextField product, amount, checkProduct, removeProduct, removeAmount;

    @FXML
    private Label result, fridgeContents, productAmountLabel, totalProductsLabel;

    private MatKjøleskap kjøleskap = new MatKjøleskap();
    private Kokebok kokebok = new Kokebok(kjøleskap);
    private KjøleskapFilLagring filLagring = new KjøleskapFilLagring(kjøleskap);

    @FXML
    private void handleMakeSalad() {
        if (kokebok.makeSalad()){
            result.setText("Salat laget!");
        } else{
            result.setText("Manglende ingredienser for salat!");
        }
    }

    @FXML
    private void handleMakePastaNMeat(){
        if (kokebok.makePastaNMeat()){
            result.setText("Pasta og kjøtt laget!");
        } else {
            result.setText("Manglende ingredienser for pasta og kjøtt!");
        }
    }

    @FXML
    private void handleMakeOmelette(){
        if (kokebok.makeOmelette()){
            result.setText("Omelette laget!");
        } else{
            result.setText("Manglende ingredienser for omelett!");;
        }
    }

    @FXML
    private void handleAddProduct() {
        String prod = product.getText();
        int qty;
        try {
            qty = Integer.parseInt(amount.getText());
            kjøleskap.addProduct(prod, qty);
            result.setText(prod + " lagt til med mengde: " + qty);
        } catch (NumberFormatException e) {
            result.setText("Ugyldig mengde! Vennligst skriv inn et tall.");
        } catch (IllegalArgumentException e) {
            result.setText("Feil: " + e.getMessage());
        }
    }

    @FXML
    private void handleRemoveProduct() {
        String prod = removeProduct.getText();
        int qty;

        try {
            qty = Integer.parseInt(removeAmount.getText());
            kjøleskap.removeProduct(prod, qty);
            result.setText(prod + " fjernet med mengde: " + qty);
        } catch (NumberFormatException e) {
            result.setText("Ugyldig mengde! Vennligst skriv inn et tall.");
        } catch (IllegalArgumentException e) {
            result.setText("Feil: " + e.getMessage());
        }
    }

    @FXML
    private void handleShowFridgeContents(){
        fridgeContents.setText(kjøleskap.getFridgeContents());
    }

    @FXML
    private void handleCheckProduct() {
        String prod = checkProduct.getText();
        int amount = kjøleskap.amountProduct(prod);
        if (amount > 0) {
            productAmountLabel.setText(prod + " mengde: " + amount);
        } else {
            productAmountLabel.setText(prod + " finnes ikke i kjøleskapet.");
        }
    }

    @FXML
    private void handleTotalProducts() {
        int total = kjøleskap.totalProducts();
        totalProductsLabel.setText("Totalt antall forskjellige produkter: " + total);
    }

    @FXML
    private void handleCleanFridge() {
        kjøleskap.cleanKjøleskap();
        fridgeContents.setText("Kjøleskapet er tomt.");
        result.setText("Kjøleskapet er nå tømt!");
    }

    @FXML
    private void handleLagreTilFil() {
        filLagring.lagreTilFil("kjøleskap.txt");
        result.setText("Kjøleskap lagret!");
    }   

    @FXML
    private void handleLesFraFil() {
        filLagring.lesFraFil("kjøleskap.txt");
        result.setText("Kjøleskap lastet inn!");
    }
}
