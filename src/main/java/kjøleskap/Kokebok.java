package kjøleskap;

public class Kokebok {
    
    private Kjøleskap kjøleskap;

    public Kokebok(Kjøleskap kjøleskap){
        this.kjøleskap = kjøleskap;
    }

    public boolean makeSalad(){
        if (kjøleskap.containsProduct("Agurk") && kjøleskap.containsProduct("Løk") 
        && kjøleskap.containsProduct("Salat") && kjøleskap.containsProduct("FetaOst") 
        && kjøleskap.containsProduct("Tomat") && kjøleskap.amountProduct("Tomat") >= 3){
            kjøleskap.removeProduct("Agurk", 1);
            kjøleskap.removeProduct("Løk", 1);
            kjøleskap.removeProduct("Salat", 1);
            kjøleskap.removeProduct("FetaOst", 1);
            kjøleskap.removeProduct("Tomat", 3);
            System.out.println("Salat har blitt laget!");
            return true;
        } else {
            System.out.println("Manglende ingredienser for pasta og kjøtt");
            return false;
        }
    }

    public boolean makePastaNMeat(){
        if (kjøleskap.containsProduct("Pasta")&&kjøleskap.containsProduct("Kjøtt")&&kjøleskap.containsProduct("Pesto")){
            kjøleskap.removeProduct("Pasta", 1);
            kjøleskap.removeProduct("Kjøtt", 1);
            kjøleskap.removeProduct("Pesto", 1);
            System.out.println("Pasta og kjøtt har blitt laget!");
            return true;
        } else {
            System.out.println("Manglende ingredienser for pasta og kjøtt!");
            return false;
        }
    }

    public boolean makeOmelette(){
        if (kjøleskap.containsProduct("Egg")&&kjøleskap.amountProduct("Egg")>=6
        &&kjøleskap.containsProduct("Ost")){
            kjøleskap.removeProduct("Egg", 6);
            kjøleskap.removeProduct("Ost", 1);
            System.out.println("Omelette har blitt laget!");
            return true;
        } else {
            System.out.println("Manglende ingredienser for omelette!");
            return false;
        }
    }

}
