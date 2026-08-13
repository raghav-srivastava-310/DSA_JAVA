package Backtracking;

public class CountSubsequenceSumIsK {
   public static int backTrack(int[] arr,int idx,int k,int sum){
       if(idx>=arr.length){
           if(sum==k){
               return 1;
           }
           return 0;
       }
      int l = backTrack(arr,idx+1,k,sum+arr[idx]);
       int r = backTrack(arr,idx+1,k,sum);

       return l+r;
   }
    public static void main(String[] args) {
     int[] nums = {1,2,3,4,5};
     int k = 5;
        System.out.println(backTrack(nums,0,k,0));
    }
}
