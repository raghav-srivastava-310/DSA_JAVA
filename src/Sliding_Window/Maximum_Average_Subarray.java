package Sliding_Window;

class Maximum_Average_Subarray {
    public static double findMaxAverage(int[] nums, int k) {
        double windowAvg =0.0 ;
        double windowSum =0.0;
        double resultAvg =0.0;

        for(int i=0;i<k;i++){
            windowSum += nums[i];
        }
        resultAvg = windowSum/k;
        for(int i=k;i<nums.length;i++){
            windowSum = windowSum - nums[i-k]+nums[i];
            windowAvg = windowSum/k;
            resultAvg = Math.max(windowAvg,resultAvg);

        }
        return resultAvg;
    }

    public static void main(String[] args) {
       int[] nums = {0,1,1,3,3};
        int k = 4;
        System.out.println(findMaxAverage(nums,k));
    }
}
