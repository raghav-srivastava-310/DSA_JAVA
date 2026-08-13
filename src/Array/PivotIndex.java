package Array;

public class PivotIndex {
    public static int pivotIndex(int[] nums) {
        int pivot;
//        int leftSum = 0 ;
//        int rightSum = 0;
        for(int i=0;i<nums.length;i++){
            pivot = i;
            int leftSum = 0 ;
            int rightSum = 0;
            if(pivot==0){
                leftSum = 0;
            }else{
                int j = pivot;
                while(j>0){

                    leftSum += nums[j-1];
                    j--;
                }
            }
            int k = pivot;
            while(k<nums.length-1){
                rightSum += nums[k+1];
                k++;
            }

            if(leftSum==rightSum){
                
                return pivot;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] nums = {1,7,3,6,5,6};
        int res = pivotIndex(nums);
        System.out.println("The Pivot Index Will Be " + res);
    }
}
