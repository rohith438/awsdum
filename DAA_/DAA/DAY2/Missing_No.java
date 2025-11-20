import java.util.*;
class Solution{
    
    public static int miss(int[] arr){
        int len = arr.length;
        
        int tot = (len+1)*(len+2)/2;//n(n+1)/2
        int sum=0;
        for(int i=0; i<len; i++){
            sum+=arr[i];
        }
        return tot-sum;
        
    }
    
    
    public static void main(String[] args){
        int siz;
        Scanner sc = new Scanner(System.in);
        siz = sc.nextInt();
        
        int[] arr = new int[siz];
        
        for(int i=0; i<siz; i++){
            arr[i]=sc.nextInt();
            
        }
        
        int sol = miss(arr);
        System.out.println(sol);
    }
}