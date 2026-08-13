package Sorting;

import java.util.Arrays;

public class Merge_Sort {
    static void mergeArray(int[] arr,int low,int mid,int high){
        int left = low;
        int right = mid+1;
        int k = low;
        int[] temp = new int[arr.length];
        while(left<=mid && right<=high){
            if(arr[left]<=arr[right]){
                temp[k] = arr[left];
                left++;
            }
          else{
                temp[k] = arr[right];
                right++;
            }
          k++;
        }
        while (left<=mid){
            temp[k] = arr[left];
            left++;
            k++;
        }
        while (right<=high){
            temp[k] = arr[right];
            right++;
            k++;
        }
        for(int i=low;i<=high;i++){
            arr[i] = temp[i];
        }
    }
    static void mergeSort(int[] arr,int low,int high){
        if(low>=high){
            return;
        }
        int mid = (low+high)/2;
        mergeSort(arr,low,mid);
        mergeSort(arr,mid+1,high);
        mergeArray(arr,low,mid,high);
    }
    public static void main(String[] args) {
        int[] nums = {9,8,1,5,6,3,2,7,4};
        int low = 0;
        int high = nums.length-1;
        mergeSort(nums,low,high);
        System.out.println(Arrays.toString(nums));
    }
}
