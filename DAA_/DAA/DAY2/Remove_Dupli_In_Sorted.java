import java.util.*;

class Remove_Dupli_In_Sorted{
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        int[] arr = {0,0,1,1,1,2,2,3,3,4,4,4,6,6};

        int len = arr.length;
        int j=0;
        for(int i=1; i<len; i++){

            if(arr[j]!= arr[i]){
                j++;
                arr[j]=arr[i];
                //j++;
            }

        }

        System.out.println(j+1);

        for(int i=0; i<len; i++){
            System.out.print(arr[i]+" ");
        }

        System.out.println();
        for(int i=0; i<j+1; i++){
            System.out.print(arr[i]+" ");
        }
    }
}