package divideixVenc;

public class Hanoi {
    public static void main(String[] args) {

        hanoi(3,"A","B", "C");
    }

    public static void hanoi (int numDiscs, String inici,
                              String auxiliar, String fi ){
        if (numDiscs==1)
            System.out.println("moure el disc: "+numDiscs+" del pal "+ inici + " al "+fi);
	    else{
            hanoi(numDiscs-1, inici, fi, auxiliar);
            System.out.println ("moure el disc: "+numDiscs+" del pal "+ inici+" al "+fi);
            hanoi(numDiscs-1, auxiliar, inici, fi);
        }
    } // fi procediment

    public static void hanoi (int numDiscs, String inici,
                              String auxiliar1,  String auxiliar2, String fi ){
        if (numDiscs==2){
            System.out.println("moure el disc del pal "+inici+" al "+auxiliar1);
            System.out.println("moure el disc del pal "+inici+" al "+fi);
            System.out.println("moure el disc del pal "+auxiliar1+"al "+fi);
        }
        else  if (numDiscs==1){
            System.out.println("moure el disc del pal "+inici+" al "+fi);
        }
        else{
            hanoi(numDiscs-2, inici, fi, auxiliar2, auxiliar1);
            System.out.println ("moure el disc del pal "+ inici+" al "+auxiliar2);
            System.out.println ("moure el disc del pal "+ inici+" al "+fi);
            System.out.println ("moure el disc del pal "+ auxiliar2+" al "+fi);
            hanoi(numDiscs-2, auxiliar1, inici,auxiliar2, fi);
        }
    } // fi procediment

}
