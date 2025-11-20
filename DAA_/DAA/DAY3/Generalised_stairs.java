import java.util.*;


class Solution{
    static int totalways=0;
    public static int numways(int nu, int mu){
        
        
        if(nu==0){
            return 1;
        }
        
        if(nu<0){
            return 0;
        }
        
        
        int totalways=0;
        for(int i=1; i<=mu; i++){
            totalways+= numways(nu-i, mu);
        }
        return totalways;
        
        
        
        
    }
    
    
    public static void main(String[] args){
        
        Scanner sc = new Scanner(System.in);
        int n, m;
        n = sc.nextInt();
        m= sc.nextInt();
        
        System.out.println(numways(n, m));
    }
    
    
    
    
}