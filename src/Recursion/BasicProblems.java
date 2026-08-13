package Recursion;

import java.util.ArrayList;
import java.util.List;

public class BasicProblems {
    public static void main(String[] args){
        int n=8;
        int a=0;
        int b=1;
        System.out.println(a);
        System.out.println(b);
        printFibonacci(a,b,n-2);
    }
    public static long factNumber(long n){
        if(n==0){

            return 1;
        }else{
          return n*factNumber(n-1);
        }

    }

    public static void printTable(int n,int i){
        if(i>10){
            return;
        }
        System.out.println(n + "*" + i + "=" + (n*i));
        printTable(n,i+1);
    }

    public static int printFibonacci(int n){
        if(n==0 || n==1){
            return n;
        }    else {
            return  printFibonacci(n-1)+printFibonacci(n-2);
        }
    }

    public static boolean isSorted(ArrayList<Integer> arr,int n){
        if(n==0 || n==1){
            return true;
        }
        return arr.get(n-1) >=arr.get(n-2) && isSorted(arr,n-1);
    }

    public static void printNumber(int n){
        if(n==6){
            return;
        }
        System.out.println(n);
        printNumber(n+1);

    }

    public static int sumOfNaturalNumbers(int n){

        if(n==0){
            return 0;
        }else {
            return n + sumOfNaturalNumbers(n - 1);
        }
    }

    public static void printFibonacci(int a,int b,int n) {
        if(n==0){
            return;
        }
       int c = a+b;
        System.out.println(c);
        printFibonacci(b,c,n-1);

    }
}
