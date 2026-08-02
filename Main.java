import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("\nL'algoritmo di Erone è un metodo assai utilizzato nelle calcolatrici di cellulari e computer per calcolare radici quadrate. Questo è un semplice programma scritto nel linguaggio Java che simula l'algoritmo, al posto di utilizzare la classe Math. Per uscire dal programma è sufficiente impartire nella console il numero '0'.");

        while (true) {
            System.out.print("\nInserire un numero del quale verrà calcolata la radice: ");
            int risposta = scanner.nextInt();
            scanner.nextLine();

            if (risposta == 0) {
                System.out.println("\nArrivederci");
                break;
            }

            System.out.println("Risultato = " + Algoritmo.formula(risposta));
        }

        scanner.close();

    }
}