package Bit_Manipulation;

import java.util.Scanner;

public class Repeating_Element_In_Array {
    public static void main(String[] args) {
//        The below Method is for non-repeating element in an array whereas all element are twice
//        int[] arr = {2,3,2,4,5,5,4,8,8};
//        int res=0;
//        for(int i = 0;i<arr.length;i++){
//             res = res^arr[i];
//        }
//        System.out.println(res);

    //The below method is used to find 2 non-repeating element where all element occur twice
        int n;
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the value of n");
        n=input.nextInt();
        int[] arr=new int[n];
        for (int i = 0; i < arr.length; i++) {
            System.out.print("Enter the arr[i] element");
            arr[i]=input.nextInt();
        }
        int res=0;
        for (int i = 0; i < arr.length; i++) {
            res=res^arr[i];
        }
        int rightmostSetBit= res& -res;
        int x=0,y=0;
        for (int num:arr){
            if((num&rightmostSetBit)!=0){
                x^=num;
            }
            else{
                y^=num;
            }

        }
        System.out.println("the two numbers are" + x +","+y);

    }
}
