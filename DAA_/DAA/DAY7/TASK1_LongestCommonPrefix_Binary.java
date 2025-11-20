class Solution {

    public int minlen(String[] strs){
        int min = strs[0].length();
        for(int i=1; i<strs.length; i++){
            if(strs[i].length() < min){
                min = strs[i].length();
            }
        }
        return min;
    }
    public boolean isPrefix(String[] strs, int low, int high){
        for(int i=0; i<strs.length; i++){
            for(int j=low;j<=high; j++ ){
                if(strs[i].charAt(j) != strs[0].charAt(j)){
                    return false;
                }
            }
        }
        return true;
    }

    public String longestCommonPrefix(String[] strs) {



        String prefix ="";
        int low =0;
        int high = minlen(strs) -1;
        
        if(strs.length==1){
            return strs[0];
        }
        int mid;
        while (low<=high){

            mid = low+(high - low)/2;
            if(isPrefix(strs, low , mid)){
                prefix+= strs[0].substring(low, mid+1);
                low = mid+1;
            }
            else{
                high = mid -1;
            }


        }
        return prefix;
        
    }
}