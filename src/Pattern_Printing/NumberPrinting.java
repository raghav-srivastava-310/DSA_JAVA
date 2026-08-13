package Pattern_Printing;

public class NumberPrinting {
    public static void main(String[] args) {
zeroOneTriangle(5);
    }
    public static void leftPyramid(){
        for (int i = 1; i <=5; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j+" ");
            }
            System.out.println();
        }
    }
    public static void invertedLeftPyramid(int rows){
        for (int i = 1; i <=rows; i++) {
            for (int j = 1; j <=rows-i+1; j++) {
                System.out.print(j);
            }
            System.out.println();
        }
    }
    public static void floydTriangle(int rows){
        int number=1;
        for (int i = 1; i <=rows; i++) {
            for (int j = 1; j <=i; j++) {
                System.out.print(number+" ");
                number++;
            }
            System.out.println();
        }
    }
    public static void zeroOneTriangle(int rows){
        for (int i = 1; i <=rows; i++) {
            for (int j = 1; j <=i; j++) {

                if((i+j)%2==0){
                    System.out.print("1");
                }else {
                    System.out.print("0");
                }
            }
            System.out.println();
        }
    }

}
