package programacioDinamica;

public class Fibonacci {

    public static int fib(int n) {
        if (n < 0) throw new IllegalArgumentException("cal un enter positiu");
        if (n <= 1) return 1;
        else {
            // no utilitzem recursivitat
            // amb la tècnica de programació dinàmica es crea un array on calculem tots els valors
            int[] taula = new int[n + 1];
            taula[0] = 1;
            taula[1] = 1;
            for (int i = 2; i <= n; i++)
                taula[i] = taula[i - 1] + taula[i - 2];
            return taula[n];
        }
    }
}
