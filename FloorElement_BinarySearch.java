import java.io.*;
import java.util.*;
//FIND THE GREATEST ELEMENT IN AN ARRAY SMALLER THAN OR EQUAL = TARGET ELEMENT
public class FloorElement_BinarySearch {
    public static void main(String[] args){
        int[] arr={2,3,5,6,7,15,18,19,22};
        int target=10;
        int res=Floor(arr,target);
        System.out.println(res);
    }
    public static int Floor(int[] arr,int target){
        int start=0,end=arr.length-1;
        while(start<=end){
            int mid=start+(end-start)/2;
            if(arr[mid]<target){
                start=mid+1;
            }
            else{
                end=mid-1;
            }
        }
        return end;
    }
    
}
