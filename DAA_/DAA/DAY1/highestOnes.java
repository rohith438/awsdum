import java.util.*;

class highestOnes{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int rows, cols;
        System.out.println("enter rows and cols: ");
        rows=sc.nextInt();
        cols = sc.nextInt();

        int[][] mat = new int[rows][cols];

        System.out.println("enter elements: ");
        for(int i=0; i<rows; i++){
            for(int j=0; j<cols; j++){
                mat[i][j] = sc.nextInt();
            }
        }

        int sortmat[][] = new int[rows][cols];
        int sor0= 0;
        int sor1 =0;
        for(int i=0; i<rows; i++){
            for(int j=0; j<cols; j++){
                if(mat[i][j]==0){
                    sor0++;
                }
            }
            for(int j=0; j<cols; j++){
                while(sor0>0){
                    sortmat[i][j]=0;
                    sor0--;
                }
                sortmat[i][j]=1;
            }

        }

        int maxc=0;
        int maxr=0;

        for(int i=0; i<rows; i++){
            int colcount=0;
            for(int j=0; j<cols;j++){
                if(mat[i][j]==1){
                    colcount++;
                }
            }
            if(colcount>maxc){
                maxc = colcount;
                maxr = i;
            }
        }

        int j=0;



        int maxcolcount=0;
        int colscount=0;
        int maxrow=0;


        for(int i=0; i<rows; i++){
            int l=0,r=mat[i].length-1;
            int mid=0;
            int index=0;
            while(l<=r){
                mid = (l+r)/2;
                if(mat[i][mid]==1){
                    index = mid;
                    r=mid-1;
                }
                else if(mat[i][mid] < 1){
                    l=mid+1;
                }
                else{
                    r=mid-1;
                }
            }
            colscount = mat[i].length-index;
            if(colscount> maxcolcount){
                maxcolcount=colscount;
                maxrow =i;

            }
        }

        System.out.println("row is "+maxr);
        System.out.println("row isssssssssss "+maxrow);
    }
}