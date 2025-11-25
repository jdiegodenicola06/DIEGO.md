import java.util.Scanner;

public class operazioneinput {
    public static void main(String[] args) {
        Scanner ClashRoyale = new Scanner(System.in);
        System.out.print("inserisci il primo numero: ");
        double a= ClashRoyale.nextDouble();
        System.out.print("inserisci il seconda numero: ");
        double b= ClashRoyale.nextDouble();

        // Calcoli
        double somma = a + b;
        double sottrazione = a - b;
        double moltiplicazione = a * b;
        
        // Controllo per evtare divisione/modulo per zero
        if (b != 0) {
            double divisione = a / b;
            double modulo = a % b;
            System.out.println("Divisione: " + divisione);
            System.out.println("Modulo: " + modulo);
        } else {
            System.out.println("Divisione e modulo non definiti (divisione per zero).");
        }

        //Stampa dei risultati
        System.out.println("Somma: " + somma);
        System.out.println("Sottrazione: " + sottrazione);
        System.out.println("Moltiplicazione: " + moltiplicazione);
    
        ClashRoyale.close();
        }
}
