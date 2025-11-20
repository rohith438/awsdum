//Binary Search
import java.util.*;

public class MedianSortedArrays{

    public static double findMedianSortedArrays(int[] A, int[] B) {
        if (A.length > B.length) {
            return findMedianSortedArrays(B, A);
        }

        int n1 = A.length, n2 = B.length;
        int low = 0, high = n1;

        while (low <= high) {
            int cut1 = (low + high) / 2;
            int cut2 = (n1 + n2 + 1) / 2 - cut1;

            int left1  = (cut1 == 0) ? Integer.MIN_VALUE : A[cut1 - 1];
            int right1 = (cut1 == n1) ? Integer.MAX_VALUE : A[cut1];

            int left2  = (cut2 == 0) ? Integer.MIN_VALUE : B[cut2 - 1];
            int right2 = (cut2 == n2) ? Integer.MAX_VALUE : B[cut2];
            if (left1 <= right2 && left2 <= right1) {
                if ((n1 + n2) % 2 == 0) {
                    return (Math.max(left1, left2) + Math.min(right1, right2)) / 2.0;
                } else {
                    return Math.max(left1, left2);
                }
            }
            // Too many elements from A → move left
            else if (left1 > right2) {
                high = cut1 - 1;
            }
            // Too few elements from A → move right
            else {
                low = cut1 + 1;
            }
        }
        return -1; 
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        int n2 = sc.nextInt();
        int[] arr1 = new int[n1];
        int[] arr2 = new int[n2];

        for (int i = 0; i < n1; i++) arr1[i] = sc.nextInt();
        for (int i = 0; i < n2; i++) arr2[i] = sc.nextInt();

        System.out.println("Median: " + findMedianSortedArrays(arr1, arr2));
    }
}

//Two Pointers
// import java.util.*;
// public class MedianSortedArrays{
//     public static double Median(int res[]){
//         int low=0;
//         int high=res.length-1;
//         int mid=low+(high-low)/2;
//         if(res.length%2==0){
//             return (res[mid]+res[mid+1])/2.0;
//         }
//         return res[mid];
//     }
//     public static int[] Combine(int arr1[],int arr2[]){
//         int i=0;
//         int j=0;
//         int k=0;
//         int len1=arr1.length;
//         int len2=arr2.length;
//         int res[]=new int[len1+len2];
//         while(i<arr1.length && j<arr2.length){
//             if(arr1[i]<=arr2[j]){
//                 res[k++]=arr1[i++];

//             }else{
//                 res[k++]=arr2[j++];

//             }
//         }
//         while(i<arr1.length){
//             res[k++]=arr1[i++];
//         }
//         while(j<arr2.length){
//             res[k++]=arr2[j++];
//         }
//         return res;
//     }
//     public static void main(String args[]){
//         Scanner sc=new Scanner(System.in);
//         int n1=sc.nextInt();
//         int n2=sc.nextInt();
//         int arr1[]=new int[n1];
//         int arr2[]=new int[n2];
//         for(int i=0; i<n1; i++){
//             arr1[i]=sc.nextInt();
//         }
//         for(int i=0; i<n2; i++){
//             arr2[i]=sc.nextInt();
//         }
//         int res[]=Combine(arr1,arr2);
//         for(int num:res){
//             System.out.print(num+" ");
//         }
//         double median=Median(res);
//         System.out.println(median);
//     }
// }