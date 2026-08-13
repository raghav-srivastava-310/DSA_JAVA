package TwoPointers;

public class ContainerWithMostWater {
    public static int maxArea(int[] height){
        int st = 0;
        int end = height.length-1;
        int tempArea = 0;
        int maxArea = 0;
        while (st<end){
            int length = end-st;
            int breadth = Math.min(height[st], height[end]);
            tempArea = length * breadth;
            maxArea = Math.max(maxArea,tempArea);
            if(height[st]<height[end]) {
                st++;
            }else{
                end--;
            }
        }
        return maxArea;
    }

    public static void main(String[] args) {
       int[] height = {1,8,6,2,5,4,8,3,7};
        System.out.println("The Max Area will be " + maxArea(height));
    }
}
