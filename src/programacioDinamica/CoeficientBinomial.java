package programacioDinamica;

public class CoeficientBinomial {

    public static void main(String[] arg){
        int n = 7; //nombre total d'alumnes
        int k = 3; //nombre d'estudiants a escollir
        System.out.println(n +" sobre "+k +" = "+binomial(n,k));
    }

    public static int binomial(int n, int k){
        if( k<0 || n<0 ) throw new IllegalArgumentException("Paràmetre incorrecte");
        if (k>n || n==0 ) return 0;
        if (k==0 || k==n) return 1;
        //utilitzant la tècnica de Programació Dinàmica es crea un array per guardar els valors
        // i així evitar repetir càlculs.
        int [][]taula= new int [n+1][k+1];
        for (int i=0; i<=n; i++)
            taula[i][0]=1; //primera columna
        for (int j=1; j<=k; j++)
            taula[0][j]=0; //primera fila
        for (int i=1; i<=n; i++)
            for (int j=1; j<=k; j++)
                taula[i][j]=taula[i-1][j-1]+taula[i-1][j];
        return taula[n][k];
    }
}
