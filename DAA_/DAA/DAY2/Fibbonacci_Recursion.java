import java.util.*;
class Solution{
    
    
    public static int fibb(int n){
        
        if(n<=1){
            return n;
        }
        return fibb(n-1)+fibb(n-2);
    }
    
    
    public static void main(String[] args){
        
        Scanner sc = new Scanner(System.in);
        int num;
        num = sc.nextInt();
        
        for(int i=0; i<num; i++){
            System.out.print(fibb(i)+" ");
        }
    }
}