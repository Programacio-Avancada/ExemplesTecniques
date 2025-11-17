package programacioDinamica;

public class NombresPrimers {

    // Volem escriure tots els nombres primers que hi ha entre 1 i n
    public static void primers (int n) {
        //definim una taula on guardarem els nombres primers
        int[] taula = new int[n];
        int i, j, nprimers;
        nprimers = 0;
        i = 2;
        System.out.println(1);
        //el natural 1 és primer, però no el posem a la taula, pensa per què?
        while (i < n) {
            // cerquem a la taula un que el divideixi
            j = 0;
            while (j < nprimers && i % taula[j] != 0) j++;
            if (j == nprimers) {
                //hem trobat un nombre primer
                taula[nprimers] = i;
                nprimers++;
                System.out.println(i);
            }
            i++; //generem el següent natural
        } //fi while
    }
}
