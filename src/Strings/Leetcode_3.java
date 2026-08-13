package Strings;

public class Leetcode_3 {
    public static int lengthOfLongestSubstring(String s) {
        String str = "";
        int j =0 ;
        int maxLength = 0;

        for(int i=0;i<s.length();i++){
            str += s.charAt(i);
            System.out.println("The str"+str);
            while(!str.equals("")){
                if(str.contains(String.valueOf(s.charAt(i)))){
                    int tempLength = str.length();
                    maxLength = Math.max(tempLength,maxLength);

                }else{
                    j++;
                }
            }
        }
        return maxLength;
    }

    public static void main(String[] args) {
        String s = "abcabcbb";
        System.out.println("The Max Length Will Be " + lengthOfLongestSubstring(s));
    }
}
