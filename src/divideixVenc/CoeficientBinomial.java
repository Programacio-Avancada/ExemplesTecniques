package divideixVenc;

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
        // utilitzant la tècnica de divideix i venç: fem una cria recursiva
        return binomial(n-1, k-1)+binomial(n-1,k);
    }

}
