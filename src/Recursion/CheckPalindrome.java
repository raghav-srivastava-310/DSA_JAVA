package Recursion;

public class CheckPalindrome {
    public static boolean checkPalindrome(String s,int i,int j){
        if(i>=j){
            return true;
        }
     if(s.charAt(i) != s.charAt(j)){
         return false;
     }
     return checkPalindrome(s,i+1,j-1);

    }
    public static void main(String[] args) {
        String s = "KanaK";
        System.out.println(checkPalindrome(s.toLowerCase(),0,s.length()-1));
    }
}
