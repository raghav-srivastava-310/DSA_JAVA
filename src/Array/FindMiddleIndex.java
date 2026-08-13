package Array;

class FindMiddleIndex {
    public static int findMiddleIndex(int[] nums) {
        int[] prefix = new int[nums.length];
        prefix[0] = nums[0];
        for(int i=1;i<nums.length;i++){
            prefix[i] = prefix[i-1] + nums[i];
        }
        for(int val : prefix){
            System.out.println(val);
        }
        int end = prefix.length-1;
        for(int i=0;i<prefix.length;i++){
            int leftSum = 0;
            int rightSum = 0;
            if(i==0){
                leftSum = 0;
            }else{
                leftSum = prefix[i-1];
            }
            if(i==end){
                rightSum = 0;
            }else{
                rightSum = prefix[end]-prefix[i];
            }
//            System.out.println("The sum will be" + "for index" + i );
//            System.out.println(i + " " + leftSum);
//            System.out.println(i + " " + rightSum);
            if(leftSum == rightSum){
                return i;
            }

        }
        return -1;
    }

    public static void main(String[] args) {
      int[] nums = {1,-1,4};
        System.out.println(findMiddleIndex(nums));
    }
}
