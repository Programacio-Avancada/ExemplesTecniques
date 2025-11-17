package divideixVenc;

public class Fibonacci {

    public static int fib(int n){
        if (n<0) throw new IllegalArgumentException("cal un enter positiu");
        switch(n){
            case 0: return 1;
            case 1: return 1;
            // amb la tècnica de divideix i venç utilitzem recursivitat
            default: return(fib(n-2)+fib(n-1));
        }
    }

}
