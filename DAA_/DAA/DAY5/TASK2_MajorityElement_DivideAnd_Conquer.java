// Given an array nums of size n, return the majority element. 
// The majority element is the element that appears more than ⌊n / 2⌋ times.

// You may assume that the majority element always exists in the array.

// Input Format:
// --------------
// Line-1: An integer n (the size of the array).
// Line-2: n space-separated integers representing the elements of the array.

// Output Format:
// --------------
// Line-1: Output a single integer, the majority element.

// Constraints:
// -------------
// 1 ≤ n ≤ 5 * 10^4
// -10^9 ≤ nums[i] ≤ 10^9


// Sample Input-1:
// ---------------
// 3
// 3 2 3

// Sample Output-1:
// 3

// Explanation:
// The number 3 appears more than n/2 times, so it is the majority element.

// Sample Input-2:
// ---------------
// 7
// 2 2 1 1 1 2 2

// Sample Output-2:
// ----------------
// 2

// Explanation:
// The number 2 appears 4 times, which is more than n/2 = 3.5, so it is the majority element.



import java.util.*;

class MajorityElement {
    public int majorityElement(int[] nums) {
        return majority(nums,0,nums.length-1);
        //WRITE YOUR CODE HERE AND RETURN MAJORITY ELEMENT
    }
    public int  majority(int nums[],int left,int right){
        if(left==right){
            return nums[left];
        }
        
        int mid=(left+right)/2;
        int leftmajor=majority(nums,left,mid);
        int rightmajor=majority(nums,mid+1,right);
        if(leftmajor==rightmajor){
            return leftmajor;
        }
        int leftCount=count(nums,leftmajor,left,right);
        int rightcount=count(nums,rightmajor,left,right);
        
        return leftCount>rightcount?leftmajor:rightmajor;
    }
    public int count(int nums[],int num,int low,int high){
        int c=0;
        for(int i=low;i<=high;i++){
            if(nums[i]==num){
                c++;
                
            }
        }
        return c;
    }
    
}

public class TASK2_MajorityElement_DivideAnd_Conquer{   
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] nums = new int[n];
        
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }
        
        MajorityElement solution = new MajorityElement();
        System.out.println(solution.majorityElement(nums));
    }
}