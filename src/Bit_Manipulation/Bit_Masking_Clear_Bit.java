package Bit_Manipulation;

public class Bit_Masking_Clear_Bit {
    public static void main(String[] args) {
        int n=5;
        int pos =2;
        int bitMask = 1<<pos;
        int numberAfterNot = ~(bitMask);
        int newNumber = numberAfterNot & n;
        System.out.println(newNumber);
    }
}
