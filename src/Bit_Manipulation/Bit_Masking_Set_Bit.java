package Bit_Manipulation;

public class Bit_Masking_Set_Bit {
    public static void main(String[] args) {
        int n=5;
        int pos=1;
        int bitMask = 1<<pos;
        int newNumber = bitMask | n;
        System.out.println(newNumber);
    }
}
