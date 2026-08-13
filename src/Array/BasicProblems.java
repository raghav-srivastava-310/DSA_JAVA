package Array;

public class BasicProblems {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7,8};
        int i = 0;
        int j=  arr.length-1;

        reverseOfArrayWithRecursion(arr,i,j);

        for(int val:arr){
            System.out.println(val);
        }
    }
    public static void sumOfArray(int[] arr){
        int sum = 0;
        for (int val : arr){
            sum +=val;
        }
        System.out.println("The sum of array is" + " " +sum);
    }

    public static int maxOfArray(int[] arr,int index,int max){
        if(index==arr.length-1){
            return max;
        }
        if(arr[index]>max){
            max=arr[index];
        }
        return maxOfArray(arr,index+1,max);
    }

    public static void reverseOfArray(int[] arr) {
        int n = arr.length;
        int i = 0;
        int j = arr.length - 1;
        while (i < n / 2) {
            int temp;
            temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
        for (int val : arr) {
            System.out.print(val);
        }
    }

    public static void reverseOfArrayWithRecursion(int[] arr,int i,int j){
       if(i>=j){
           return;
       }
       int temp = arr[i];
       arr[i] = arr[j];
       arr[j] = temp;

       reverseOfArrayWithRecursion(arr,i+1,j-1);

     }
}
