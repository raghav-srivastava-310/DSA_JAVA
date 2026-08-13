package Backtracking;

import java.util.ArrayList;
import java.util.List;

public class PrintAnyOneSubsetSumIsK {
    static boolean backtrack(int idx,int[] arr,List<Integer> list ,int k,int sum){
        if(idx >= arr.length){
            if(sum == k){
                System.out.println(list);
                return true;
            }
            return false;
        }
        list.add(arr[idx]);
        if(backtrack(idx+1,arr,list,k,sum+arr[idx])==true){
            return true;
        }
        list.removeLast();
        if(backtrack(idx+1,arr,list,k,sum)==true){
            return true;
        }
        return false;
    }
    public static void main(String[] args) {
        int[] nums = {1,2,1,6};
        int k =5;
        List<Integer> list = new ArrayList<>();
        System.out.println(backtrack(0,nums,list,k,0));
    }
}
