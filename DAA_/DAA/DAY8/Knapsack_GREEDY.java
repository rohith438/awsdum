import java.util.Arrays;
import java.util.Scanner;
import java.util.*;

class Item implements Comparable<Item>{
    long value, weight;

    // Constructor
    public Item(long value, long weight) {
        this.value = value;
        this.weight = weight;
    }
    
    public int compareTo(Item i){
        return (int)i.value/(int)i.weight - (int)this.value/(int)this.weight;
        // float r1 = this.value/this.weight;
        // float r2 = i.value/this.weight;
        
        // return r2.compareTo(r1);
    }
}

class Solution {

    // Function to get the maximum value we can get
    public static double getMaxValue(long W, Item[] items) {
        double totalValue = 0.0;
        //IMPLEMENT YOUR CODE HERE AND RETURN totalValue;
        Arrays.sort(items);
        
        
        for(int i=0; i<items.length; i++){
            if(W==0){
                break;
            }
            if(W>items[i].weight){
                totalValue+=items[i].value;
                W-=items[i].weight;
            }
            else{
            totalValue+=((double)W/items[i].weight)*items[i].value;
            W=0;}
        }
        return totalValue;


    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input number of items and knapsack capacity
        int n = sc.nextInt();
        long W = sc.nextLong();

        // Input value and weight for each item
        Item[] items = new Item[n];
        for (int i = 0; i < n; i++) {
            long value = sc.nextLong();
            long weight = sc.nextLong();
            items[i] = new Item(value, weight);
        }

        // Call the function and print the maximum value
        System.out.printf("%.2f\n", getMaxValue(W, items));

        sc.close();
    }
}