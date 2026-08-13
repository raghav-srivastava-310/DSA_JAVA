package Java_Locale_Formatter;

import java.text.NumberFormat;
import java.util.Locale;
import java.util.Scanner;

public class Currency_Converter {
    public static void main(String[] args) {
        Scanner sc =  new Scanner(System.in);
        double payment = sc.nextDouble();

        Locale indiaLocale = new Locale("en","IN");

        NumberFormat indiaFormat = NumberFormat.getCurrencyInstance(indiaLocale);
        NumberFormat usFormat = NumberFormat.getCurrencyInstance(Locale.US);
        NumberFormat chinaFormat = NumberFormat.getCurrencyInstance(Locale.CHINA);
        NumberFormat franceFormat =  NumberFormat.getCurrencyInstance(Locale.FRANCE);

        System.out.println("US: " + usFormat.format(payment));
        System.out.println("India: " + indiaFormat.format(payment));
        System.out.println("China: " + chinaFormat.format(payment));
        System.out.println("France: " + franceFormat.format(payment));
    }



}
