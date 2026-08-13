package Backtracking;

import java.util.ArrayList;
import java.util.List;

public class PrintSubset {
    public static void printSubsets(List<Integer> list,int[] arr,int idx){
        if(idx>=arr.length){

            System.out.print(list);
            System.out.print(" ");
            return;
        }
        list.add(arr[idx]);
        printSubsets(list,arr,idx+1);
        list.remove(list.size()-1);
        printSubsets(list,arr,idx+1);
    }
    public static void main(String[] args) {
        int[] nums = {3,2,1};
        List<Integer> list = new ArrayList<>();
        printSubsets(list,nums,0);
    }
}
