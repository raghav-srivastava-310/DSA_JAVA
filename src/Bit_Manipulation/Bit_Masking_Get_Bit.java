package Bit_Manipulation;

public class Bit_Masking_Get_Bit {
    public static void main(String[] args) {
        int i = 3;
        int n = 5;
        int bitMask = 1<<i;
        if((bitMask & n)==0){
            System.out.println("bit was zero");
        }else{
            System.out.println("bit was one");
        }

    }
}
