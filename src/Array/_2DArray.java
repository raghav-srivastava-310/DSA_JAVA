package Array;

import java.util.Scanner;

public class _2DArray {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int rows = input.nextInt();
        int col = input.nextInt();
        int[][] arr = new int[rows][col];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < col; j++) {
                System.out.print("Enter the ["  + i +  "] [" + j + "]Element");
                arr[i][j]=input.nextInt();
            }
            System.out.println(" ");
        }
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < col; j++) {
                System.out.print(arr[i][j]);
            }
            System.out.println(" ");
        }
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < col; j++) {

              if (arr[i][j]==9){
                  System.out.print("The Element in [" + i + "][" + j + " ] position ");
                  break;
              }
            }
        }

    }
}
