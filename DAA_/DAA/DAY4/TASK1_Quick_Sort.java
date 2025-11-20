// import java.util.*;

// class QuickSort {

//     // Function to perform QuickSort on arr[low…high]
//     public void quickSort(int[] arr, int low, int high) {
//         //WRITE YOUR CODE HERE

//         if(low<high){
//             int pindex = partition(arr, low, high);
//             quickSort(arr, low, pindex-1);
//             quickSort(arr, pindex+1, high);
//         }
//     }

//     public static int partition(int[] arr, int low, int high){
//         int pivot = arr[low];
//         int i = low+1;
//         for(int j=low+1; j<=high; j++){
//             if(arr[j] < pivot){
//                 swap(arr, i, j);
//                 i++;
//             }
//         }
//         swap(arr, low, i-1);
//         return i-1;
//     }
//     public static void swap(int[] arr, int i, int j){
//         int temp = arr[i];
//         arr[i] = arr[j];
//         arr[j] = temp;

//     }
// }
// public class Solution{
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int[] arr = new int[n];

//         for (int i = 0; i < n; i++) {
//             arr[i] = sc.nextInt();
//         }

//         QuickSort sorter = new QuickSort();
//         sorter.quickSort(arr, 0, n - 1);

//         for (int i = 0; i < n; i++) {
//             System.out.print(arr[i] + " ");
//         }
//     }
// }
import java.util.*;

class TASK1_Quick_Sort {

    public static int[] quickSort(int[] arr, int low, int high) {

        if (low < high) {
            int pindex = partition(arr, low, high);
            quickSort(arr, low, pindex - 1);
            quickSort(arr, pindex + 1, high);
        }
        return arr;

    }

    public static int partition(int[] arr, int low, int high) {

        int pivot = arr[low];
        int i = high;
        // int j = high;
        for (int j = high; j > low; j--) {
            if (arr[j] >= pivot) {
                swap(arr, i, j);
                i--;
            }
        }

        swap(arr, low, i );

        return i ;
    }

    public static void swap(int[] arr, int i, int j) {
        if (i == j) {
            return;
        }
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        quickSort(arr, 0, n - 1);
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
        sc.close();

    }
}