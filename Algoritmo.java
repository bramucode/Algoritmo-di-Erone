public class Algoritmo {
    public static double formula(int a) {
        double risultato = a;
        for (int i = 0; i != 6; i++) {
            risultato = 1.0/2.0 * (risultato + a/risultato);
            System.out.println(risultato);
        }
        return risultato;
    }
}
