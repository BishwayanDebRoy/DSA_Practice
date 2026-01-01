package Arrays;
public class LargestNumBrute{

       static void bubbleSort(int arr[], int n){
        int i, j, temp;
        boolean swapped;
        for (i = 0; i < n - 1; i++) {
            swapped = false;
            for (j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    
                    // Swap arr[j] and arr[j+1]
                    temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }

            // If no two elements were
            // swapped by inner loop, then break
            if (swapped == false)
                break;
        }
    }
    
    public static void main(String[] args) {
        int arr[]={4,2,1,6,7,3};
        int n=arr.length;
        bubbleSort(arr, n);
        System.out.println(arr[n-1]);
        
    }

}

//The time complextiy is O(N^2) because of bubble sort and space complexity is O(1) because we are not using any extra space here.
//If we use merge sort or quick sort the time complexity can be O(NlogN) which is better than bubble sort.