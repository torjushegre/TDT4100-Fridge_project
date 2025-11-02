package kjøleskap;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class KjøleskapTestJunit {

    MatKjøleskap kjøleskap;
    Kokebok kokebok;
    KjøleskapFilLagring fillagring;

    @BeforeEach
    void setUp(){
        kjøleskap = new MatKjøleskap();
        kokebok = new Kokebok(kjøleskap);
        fillagring = new KjøleskapFilLagring((MatKjøleskap)kjøleskap);
    }

    @Test
    public void testConstructors(){
        assertNotNull(kjøleskap);
        assertNotNull(kokebok);
        assertNotNull(fillagring);
    }

    @Test
    public void testMatKjøleskap(){
        kjøleskap.addProduct("Egg",6);
        kjøleskap.addProduct("Ost",1);

        assertFalse(kjøleskap.containsProduct("Pesto"),"containsProduct gjenkjenner ikke riktig");
        assertTrue(kjøleskap.containsProduct("Egg"),"containsProduct gjenkjenner ikke riktig");

        assertEquals(6,kjøleskap.amountProduct("Egg"),"amountProduct returnerer ikke riktig verdi");
        assertEquals(1,kjøleskap.amountProduct("Ost"),"amountProduct returnerer ikke riktig verdi");

        assertEquals(2,kjøleskap.totalProducts(),"totalProducts returnerer ikke riktig antall products");
        kjøleskap.cleanKjøleskap();
        assertEquals(0,kjøleskap.totalProducts(),"cleanKjøleskap fjerner ikke alle products!");

    }
    
    @Test
    public void testRemoveProduct(){
        kjøleskap.addProduct("Melk", 2);
        
        assertEquals(2, kjøleskap.amountProduct("Melk"));
        
        kjøleskap.removeProduct("Melk", 1);
        
        assertEquals(1, kjøleskap.amountProduct("Melk"), "Melk skulle blitt redusert med 1!");
        
        kjøleskap.removeProduct("Melk", 1);
        
        assertFalse(kjøleskap.containsProduct("Melk"), "Melk skulle blitt fjernet helt!");
    }

    @Test
    public void testMakePastaNMeat(){
        kjøleskap.addProduct("Pasta", 1);
        kjøleskap.addProduct("Kjøtt", 1);
        kjøleskap.addProduct("Pesto", 1);

        assertTrue(kokebok.makePastaNMeat(), "Pasta og kjøtt skulle blitt laget!");
        
        assertFalse(kjøleskap.containsProduct("Pasta"), "Pasta skulle vært brukt opp!");
        assertFalse(kjøleskap.containsProduct("Kjøtt"), "Kjøtt skulle vært brukt opp!");
        assertFalse(kjøleskap.containsProduct("Pesto"), "Pesto skulle vært brukt opp!");
    }

    @Test
    public void testOmeletteOppskrift(){
        kjøleskap.addProduct("Egg",6);
        kjøleskap.addProduct("Ost",1);

        assertTrue(kokebok.makeOmelette(), "Omelett skal kunne lages når det er nok ingredienser!");
        assertFalse(kokebok.makeOmelette(), "Ingrediensene skulle blitt brukt opp!");

        assertEquals(0, kjøleskap.amountProduct("Egg"), "Egg skulle vært brukt opp!");
        assertEquals(0, kjøleskap.amountProduct("Ost"), "Ost skulle vært brukt opp!");    
    }

    @Test
    public void testFileStorage(){
        kjøleskap.addProduct("Egg", 5);
        fillagring.lagreTilFil("test_kjøleskap.txt");

        MatKjøleskap nyttKjøleskap = new MatKjøleskap();
        KjøleskapFilLagring nyFillagring = new KjøleskapFilLagring(nyttKjøleskap);
        
        nyFillagring.lesFraFil("test_kjøleskap.txt");

        assertEquals(5, nyttKjøleskap.amountProduct("Egg"), "Egg skulle blitt lastet inn fra fil!");
    }

}
