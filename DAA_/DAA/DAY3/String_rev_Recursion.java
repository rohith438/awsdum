// import java.util.*;
// class Solution{
    
//     public static String rev(String st, String res){
//         if(st.isEmpty()){
//             return res;
//         }
        
//         return ""+st.charAt(st.length()-1)+rev(st.substring(0,st.length()-1), res);
        
        
//     }
    
    
//     public static void main(String[] args){
        
//         Scanner sc = new Scanner(System.in);
//         String str;
//         str = sc.nextLine();
        
//         System.out.println(rev(str,""));
//     }
// }

import java.util.*;

class Solution{
    
    public static String rev(String str){
        
        int len = str.length();
        if(len ==0){
            return "";
        }
        char res = str.charAt(len-1);
        return res+rev(str.substring(0, len-1));
        
    }
    
    
    public static void main(String[] args){
        
        Scanner sc = new Scanner(System.in);
            
            String str;
            str = sc.nextLine();
            System.out.println(rev(str));
        
    }
}