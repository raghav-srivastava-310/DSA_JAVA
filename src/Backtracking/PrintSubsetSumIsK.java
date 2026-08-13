package Backtracking;

import java.util.ArrayList;
import java.util.List;

public class PrintSubsetSumIsK {
    public static void backTrack(int idx,int[] arr,List<Integer> list,int sum,int k){
        if(idx>=arr.length){
            if(sum == k){
                System.out.println(list);
            }
            return;
        }
        list.add(arr[idx]);
        backTrack(idx+1,arr,list,sum+arr[idx],k);
        list.removeLast();

        backTrack(idx+1,arr,list,sum,k);
    }
    public static void main(String[] args) {
        int k = 6;
        int[] arr = {1,2,3,4,5,6};
        int sum = 0;
        List<Integer> list = new ArrayList<>();
        backTrack(0,arr,list,sum,k);

    }
}
