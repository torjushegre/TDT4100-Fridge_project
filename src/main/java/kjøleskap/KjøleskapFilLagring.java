package kjøleskap;

import java.io.FileReader;
import java.io.FileWriter;
import java.text.SimpleDateFormat;
import java.util.Date;

public class KjøleskapFilLagring {
    private MatKjøleskap kjøleskap;

    public KjøleskapFilLagring(MatKjøleskap kjøleskap) {
        this.kjøleskap = kjøleskap;
    }

    public void lagreTilFil(String filnavn) {
        try {
            FileWriter writer = new FileWriter("src/main/java/kjøleskap/"+filnavn);

            SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            String dato = formatter.format(new Date());

            writer.write("Dato: " + dato + "\n");

            for (String produkt : kjøleskap.getMatvarer().keySet()) {
                writer.write(produkt + ";" + kjøleskap.amountProduct(produkt) + "\n");
            }
            writer.close();
            System.out.println("Kjøleskapet ble lagret!");
        } catch (Exception e) {
            System.out.println("Kunne ikke lagre: " + e.getMessage());
        }
    }

    public void lesFraFil(String filnavn) {
        try {
            FileReader reader = new FileReader("src/main/java/kjøleskap/"+filnavn);
            StringBuilder innhold = new StringBuilder();
            int i;
            while ((i = reader.read()) != -1) {
                innhold.append((char) i);
            }
            reader.close();

            String[] linjer = innhold.toString().split("\n");

            for (int j = 1; j < linjer.length; j++) {
                String[] deler = linjer[j].split(";");
                if (deler.length == 2) {
                    String produkt = deler[0];
                    int mengde = Integer.parseInt(deler[1]);
                    kjøleskap.addProduct(produkt, mengde);
                }
            }
            System.out.println("Kjøleskapet ble lastet inn!");
        } catch (Exception e) {
            System.out.println("Kunne ikke lese fra fil: " + e.getMessage());
        }
    }
}
