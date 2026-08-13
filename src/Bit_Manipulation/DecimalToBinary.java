package Bit_Manipulation;

import java.util.Scanner;

public class DecimalToBinary {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the binary number:");
        int n = input.nextInt();
        printBinary(n);
    }
    public static void printBinary(int n){

        if (n==0){
            System.out.println(0);
            return;
        }
        String binary = "";

        while(n>0){
            binary = (n%2)+binary;

            n=n/2;
        }
        System.out.println(binary);

    }

}
