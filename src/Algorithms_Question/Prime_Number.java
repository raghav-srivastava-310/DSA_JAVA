package Algorithms_Question;

import java.util.Arrays;

public class Prime_Number {
    public static void main(String[] args) {
boolean[] isPrime = sieveOfEratothenes(20);
        for (int i = 0; i < 20; i++) {
            System.out.println(i + "" + isPrime[i]);
        }
    }
    static boolean[] sieveOfEratothenes(int n){
        boolean[] isPrime = new boolean[n+1];
        Arrays.fill(isPrime,true);
        isPrime[0]=false;
        isPrime[1]=false;
        for (int i = 2; i*i<=n; i++) {
            for (int j = 2*i; j <=n ; j++) {
                isPrime[j]=false;
            }
        }
        return isPrime;
    }
}
