import java.util.*;

class Solution{
    
    public static void rotate(int[] arr, int d){
        
        int len = arr.length;
        d=d%len;
        
        rev(arr, 0, len-1);
        rev(arr, 0, d-1);
        rev(arr, d, len-1);
    }
    public static void rev(int[] arr, int start, int end){
        
        while(start<end){
            int temp =arr[start];
            arr[start]=arr[end];
            arr[end]=temp;
            start++;
            end--;
        }
    }
    
    
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int siz;
        siz = sc.nextInt();
        int arr[] = new int[siz];
        for(int i=0; i<siz; i++){
            arr[i]=sc.nextInt();
        }
        
        // rev(arr,0,arr.length-1);
        // for(int i=0; i<siz; i++){
        //     System.out.print(arr[i]+" ");
        // }
        
        int d;
        d =sc.nextInt();
        rotate(arr, d);
        for(int i=0; i<siz; i++){
            System.out.print(arr[i]+" ");
        }
            
    }
}