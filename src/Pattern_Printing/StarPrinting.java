package Pattern_Printing;

import java.util.Scanner;

public class StarPrinting {
    public static void main(String[] args) {
       int a =5;

        System.out.println(++a);
    }
    public static void printHollowRectangle(int row,int column){
        for(int i=1;i<=row;i++){
            for(int j=1;j<=column;j++){
                if(i==1||j==1||i==row||j==column){
                    System.out.print("*");
                }else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
    public static void leftHalfPyramid(int row){
        for(int i=0;i<row;i++){
            for(int j=0;j<=i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    public static void invertedHalfPyramid(int row){
        for(int i=0;i<row;i++){
            for(int j=row;j>i;j--){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    public static void rightHalfPyramid(int row){
        for(int i=1;i<=row;i++){
            for(int j=1;j<=row-i;j++){
                System.out.print(" ");
            }
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    public static void butterflyPattern(){
        int n=5;

        //Upper Half
        for (int i =1; i <= n; i++) {
            for (int j = 1; j <=i; j++) {
                System.out.print("*");
            }
            //Spaces
            int spaces = 2 * (n-i);
            for(int j =1;j<=spaces;j++){
                System.out.print(" ");
            }
            //
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
        //Lower Half
        for (int i =n; i >=1; i--) {
            for (int j = 1; j <=i; j++) {
                System.out.print("*");
            }
            //Spaces
            int spaces = 2 * (n-i);
            for(int j =1;j<=spaces;j++){
                System.out.print(" ");
            }
            //
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public static void reverseString(StringBuilder sb){
        for (int i = 0; i < sb.length()/2; i++) {
           int front = i;
           int back = sb.length()-1-i;
           char fronChar = sb.charAt(front);
           char backChar = sb.charAt(back);
           sb.setCharAt(front,backChar);
           sb.setCharAt(back,fronChar);
        }
        System.out.println(sb);
    }



}
