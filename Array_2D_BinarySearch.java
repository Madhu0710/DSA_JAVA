import java.util.*;//STAIRCASE APPROACH
public class Array_2D_BinarySearch {
    public static void main(String[] args) {
        int[][] arr={
            {1,2,3,4},
            {5,6,7,8},
            {9,10,11,12},
            {13,14,15,16}};
            int target=11;
            System.out.println(Arrays.toString(BinarySearch(arr,target)));
    }
    public static int[] BinarySearch(int[][] arr,int target){
        int r=0;
        int c=arr[0].length-1;
        while(r<arr.length && c>=0){
            if(target==arr[r][c]){
                return new int[]{r,c};
            }
            if(target<arr[r][c]){
                c--;
            }
            else{
                r++;
            }
        }
        return new int[]{-1,-1};

    }
}
