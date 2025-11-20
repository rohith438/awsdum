import java.util.*;

class Solution{
    
    public static int sos(int n){
        int sum=0;
        while(n>0){
            int r= n%10;
            sum+=r*r;
            n=n/10;
        }
        return sum;
    }
    
    // public static boolean isHappy(int n){
        
    //     int slow =n;
    //     int fast = sos(n);
        
    //     while(fast!= slow){
    //         slow =sos(slow);
    //         fast = sos(sos(fast));
            
    //     }
    //     return fast==1;
        
    // }
    
    public static boolean isHappy(int n){
        if(sos(n)==1){
            return true;
        }
        if(sos(n)==4){
            return false;
        }
        return isHappy(sos(n));
    }
    
    
    public static void main(String[] args){
        
        Scanner sc = new Scanner(System.in);
        
        int n;
        n= sc.nextInt();
        
        
        System.out.println(isHappy(n));
    }
}



