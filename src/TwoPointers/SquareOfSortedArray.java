package TwoPointers;

import java.util.ArrayList;
import java.util.Collections;

public class SquareOfSortedArray {
    public static void main(String[] args) {
        int[] arr ={-4,-1,0,3,10};
        ArrayList<Integer> pos = new ArrayList<>();
        ArrayList<Integer> neg = new ArrayList<>();
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]<=0){
                neg.add(arr[i]);
            }else{
                pos.add(arr[i]);
            }
        }

        for (int i = 0; i < pos.size(); i++) {
            pos.set(i, pos.get(i)* pos.get(i));
        }

        neg.replaceAll(i -> i * i);

        Collections.reverse(neg);


        int st = 0;
       int end = 0;
       int n = pos.size();
       int m = neg.size();
       int id=0;
       int[] res = new int[m+n];
        while (st<n && end<m){
            if(pos.get(st)< neg.get(end)){
                res[id]= pos.get(st);
                st++;
                id++;
            } else if (pos.get(st)>neg.get(end)) {
                res[id]= neg.get(end);
                end++;
                id++;
            }
            else {
                res[id] = pos.get(st);
                id++;
                st++;
            }
        }
        while (st<n){
         res[id]= pos.get(st);
         st++;
         id++;
        }
        while (end<m){
            res[id]= neg.get(end);
            end++;
            id++;
        }

       for (int val : res){
           System.out.println(val);
       }

    }
}
