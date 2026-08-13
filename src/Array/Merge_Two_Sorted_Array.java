package Array;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Merge_Two_Sorted_Array {
    public static double mergeSortedArray(int[]nums1,int[] nums2){
        int n = nums1.length;
        int m = nums2.length;
        double median = 0;
        double[] sortedArray = new double[m+n];
        int i =0 ;
        int j = 0;
        int k =0 ;
        while(i<n&&j<m){
            if(nums1[i]<nums2[j]){
                sortedArray[k] = nums1[i];
                k++;
                i++;
            }else if(nums1[i]>nums2[j]){
                sortedArray[k] = nums2[j];
                j++;
                k++;
            }else{
                sortedArray[k] = nums1[i];
                i++;
                k++;
            }
        }
        while(i<n){
            sortedArray[k]=nums1[i];
            i++;
            k++;
        }
        while(j<m){
            sortedArray[k]=nums2[j];
            j++;
            k++;
        }

//  System.out.println("The  sorted array are " + Arrays.toString(Arrays.stream(sortedArray).toArray()));
        int len = sortedArray.length;

        if(len%2!=0){
            median = sortedArray[len/2];
//            System.out.println(median);
        }else{
            median = (sortedArray[(len/2)-1] + sortedArray[(len/2)])/2;
        }
//        System.out.println(median);
        return median;

    }

        public static List<Integer> selfDividingNumbers(int left, int right) {
            List<Integer> arr =  new ArrayList<>();
            for(int i = left;i<=right;i++){
                int num = i;
                boolean flag = true;
                while(num>=0){
                    int temp = num%10;
                    if(i%temp!=0){
                        flag = false;

                        break;
                    }
                    num /= 10;
                }
                if(flag){
                    arr.add(i);
                }




            }
            return arr;
        }

    public static void main(String[] args) {

       List<Integer> res = selfDividingNumbers(47,85);
        System.out.println(res);
    }
}
