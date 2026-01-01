package Arrays;

public class LargestNumOptimised {
    public static void main(String[] args) {
        int arr[]={1,5,6,2,7,4};
        int largest=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>largest){
                largest=arr[i];
            }
        }
        System.out.println(largest);
    }
}

//The time complexity is O(N) because of traversing the whole array to check the largest number.
//The space complexity remains O(1) because we have not used any extra space.