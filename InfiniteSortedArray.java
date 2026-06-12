import java.io.*;
public class InfiniteSortedArray {
    public static void main(String[] args){
        int[] arr={1,2,3,4,6,7,9,10,23,45,67,85,94,99,100,103,175};
        int target=99;
        int res=binarySearch(arr,target);
        System.out.println(res);
    }
    public static int binarySearch(int[] arr,int target){
            int start=0;
            int end=1;
            while(target>arr[end]){
                    int temp=end+1;
                    end=end+(end-start+1)*2;
                    start=temp;
                    }
                while(start<=end){
                int mid=start+(end-start)/2;
                 if(arr[mid]==target){
                    return mid;
                 }
                else if(target<arr[mid]){
                    end=mid-1;
                }
                else{
                    start=mid+1;
                }
            } 
        
        return -1;  
                  

    }
}
