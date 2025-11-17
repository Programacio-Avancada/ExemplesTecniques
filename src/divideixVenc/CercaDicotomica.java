package divideixVenc;

public class CercaDicotomica {

    public static void main(String[] args) {
        int[] X = {3, 11, 13, 18, 20, 25, 30, 32};
        int xBuscat = 13;

        int index = cercaDicotomica(X, 0, X.length-1, xBuscat);

        if (index == -1) {
            System.out.println("No s'ha trobat el número.");
        }
    }

    public static int cercaDicotomica(int[] X, int inici, int fi, int xBuscat){
        if( inici > fi) return -1;
        int mig = (inici + fi)/2;
        if( X[mig] == xBuscat ){
            System.out.println("L'hem trobat a la posició "+ mig);
            return mig;
        }
        if( X[mig] > xBuscat){
            System.out.println("Mig " + X[mig] + " és més gran");
            return cercaDicotomica(X, inici, mig-1, xBuscat);
        }else{
            System.out.println("Mig " + X[mig] + " és més petit");
            return cercaDicotomica(X, mig +1, fi, xBuscat);
        }
    }

}
