class Solution {
    public int majorityElement(int[] nums) {

        int count=0;
        int ele=nums[0];
        int l = nums.length;
        for(int i=0;i<l; i++){
            if(count ==0){
                ele = nums[i];
                count++;
            }
            else if(nums[i]==ele){
                count++;
            }
            else{
                count--;
            }
        }
       
        int count1=0;
        for(int i=0; i<l; i++){
            if(nums[i]==ele){
                count1++;
            }
        }
        if(count1>l/2){
            return ele;
        }
        return -1;        
    }
}