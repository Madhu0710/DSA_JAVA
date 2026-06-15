import java.util.*;
public class StrictlySorted_2D_Array {
    public static void main(String[] args) {
         int[][] arr={
            {1,2,3,4},
            {5,6,7,8},
            {9,10,11,12},
            {13,14,15,16}};
            int target=16;
            
              System.out.println(Arrays.toString(ReducingArray(arr,target)));
    }
    public static int[] BinarySearch(int[][] arr,int row,int scol,int ecol,int target){
        while(scol<=ecol){
            int mid=scol+(ecol-scol)/2;
            if(target==arr[row][mid]){
                return new int[]{row,mid};
            }
            if(target<arr[row][mid]){
                ecol=mid-1;
            }
            else{
                scol=mid+1;
            }
        }
        return new int[]{-1,-1};

    }
    public static int[] ReducingArray(int[][] arr,int target){
        int rows=arr.length;
        int cols=arr[0].length;
        if(rows==1){
           return BinarySearch(arr,0,0,cols-1,target);
        }
        int rstart=0;
        int rend=rows-1;
        int cmid=cols/2;
        while(rstart<(rend-1)){
            int mid=rstart+(rend-rstart)/2;
            if(target==arr[mid][cmid]){
                return new int[]{mid,cmid};
            }
            if(target<arr[mid][cmid]){
                rend=mid;
            }
            else{
                rstart=mid;
            }
        }
        System.out.println(rstart+" "+rend);
        //Contains only two rows
        //Serach in cmid whteher contains target
       if(target==arr[rstart][cmid]){
        return new int[]{rstart,cmid};
       }
       if(target==arr[rstart+1][cmid]){
        return new int[]{rstart+1,cmid};
       }
       //search in each halfs(total 4)
       if(target<=arr[rstart][cmid-1]){
         System.out.println("1");
        return BinarySearch(arr,rstart,0,cmid-1,target);
       }
       if(target>=arr[rstart][cmid+1]&& target<=arr[rstart][cols-1]){
         System.out.println("2");
        return BinarySearch(arr,rstart,cmid+1,cols-1,target);
       }
       if(target<=arr[rstart+1][cmid-1]){
         System.out.println("3");
        return BinarySearch(arr,rstart+1,0,cmid-1,target);
       }
       if(target>=arr[rstart+1][cmid+1]){
         System.out.println("4");
        return BinarySearch(arr,rstart+1,cmid+1,cols-1,target);
        
       }

 return new int[]{-1,-1};
    }
    
}
