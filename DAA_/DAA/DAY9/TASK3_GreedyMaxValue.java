import java.util.*;

class Solution {
    public int maximumSwap(int num) {
        //WRITE YOUR CODE HERE AND RETURN integer
        List<Integer> res = new ArrayList<>();
        while(num>=0){
            int r = num%10;
            res.add(r);
            num= num/10;
        }
        
        
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(new Solution().maximumSwap(n));
    }
}