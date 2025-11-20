import java.util.*;

class TASK1_PeakNeighbor_DivideAndConquer {

    public static ArrayList<Integer> peakFind(List<Integer> list) {

        ArrayList<Integer> res = new ArrayList<>();

        if (list.get(0) > list.get(1)) {
            res.add(list.get(0));
        }
        for (int i = 1; i < list.size() - 1; i++) {
            if (list.get(i - 1) < list.get(i) && list.get(i + 1) < list.get(i)) {
                res.add(list.get(i));
            }

        }
        if (list.get(list.size() - 1) > list.get(list.size() - 2)) {
            res.add(list.get(list.size() - 1));
        }
        return res;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        List<Integer> list = new ArrayList<>();

        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            list.add(sc.nextInt());
        }

        ArrayList<Integer> peaklist = peakFind(list);
        Collections.sort(peaklist);
        System.out.println(peaklist);
        sc.close();
    }

}

// public class TASK1_PeakNeighbor_DivideAndConquer {

// }


import java.util.*;
class Solution{
    static void peakHouse(int[] arr, int low,int high, ArrayList<Integer> peaks){
        if(low>high){
            return;
        }
        int middle=low+(high-low)/2;
        if((middle==0 || arr[middle]>arr[middle-1]) && (middle==arr.length-1||arr[middle]>arr[middle+1])){
            peaks.add(arr[middle]);
        }
        peakHouse(arr,low,middle-1,peaks);
        peakHouse(arr,middle+1,high,peaks);
    }
    
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int low=0;
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        ArrayList<Integer> peaks=new ArrayList<>();
        peakHouse(arr,low,n-1,peaks);
        Collections.sort(peaks);
        System.out.print(peaks);
        
        
    }
}
