package Bit_Manipulation;

public class Bit_Masking_Update_Bit {
    public static void main(String[] args) {
     int n = 5;
     int pos = 3;
     int bitMask = 1<<pos;

     int res = bitMask | n;
        System.out.println(res);
    }
}
