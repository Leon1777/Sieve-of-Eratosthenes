import java.io.*;
import java.util.*;

public class Sieve {
    public static void main(String[] args) {
        Scanner scanner= new Scanner(System.in);
        System.out.print("Pls enter int: ");
        int zahl= scanner.nextInt();
        long startTime = System.nanoTime();

        sieve(zahl);

        long stopTime = System.nanoTime();
        double elapsedMillis = (stopTime - startTime) / 1_000_000.0;
        System.out.println(elapsedMillis + " ms");
        
        //prettyPrint(sieve(zahl));
    }
    
    //public static void prettyPrint(boolean wert)


    public static void sieve(int n) {
        
        /*int[] arr = new int[n+1];
        
        for (int i = 1; i <= n; i++) {
            arr[i] = i;
        }
        */
        
        boolean[] boolarr = new boolean[n+1];
        Arrays.fill(boolarr, true);

        // 0 and 1 are not prime
        boolarr[0] = false;
        boolarr[1] = false;
        
        //
        for (int j = 2; j*j <= n; j++) { // opt. j*j, outer loop otherwise runs unnecessary far
            for (int u = 2; j*u <= n; u++) {
                System.out.println("zuerst " + j);
                System.out.println("zweite " + u);
                System.out.println("*" + j*u);
                
                // mark as not prime
                boolarr[j * u] = false;
            }
            
        }
        
        System.out.println(Arrays.toString(boolarr));
        
        if (boolarr[n] == true) {
            System.out.println(n + " is a prime!");
        } else {
            System.out.println(n + " is not a prime!");
        }
        
        //System.out.println("Your number is prime: " + boolarr[n]);
    }


}