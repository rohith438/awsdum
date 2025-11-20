import java.util.*;
class Solution {
	public int maxProfit(int prices[]) {
        //WRITE YOUR CODE HERE
        int maxprofit = 0;
        
        int minprice = Integer.MAX_VALUE;
        for(int price : prices){
            
            if(price < minprice){
                minprice = price;
            }
            int profit = price - minprice;
            if(profit > maxprofit){
                maxprofit = profit;
            }
            
        }
        return maxprofit;
    }

	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		String[] ar = sc.nextLine().split(" ");
        int n = ar.length;
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = Integer.parseInt(ar[i]);
        }
		System.out.println(new Solution().maxProfit(arr));
	}
}
