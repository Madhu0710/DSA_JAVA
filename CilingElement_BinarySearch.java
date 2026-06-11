//FIND THE SMALLEST ELEMENT IN AN ARRAY GREATER THAN OR EQUAL = TARGET ELEMENT
import java.io.*;
import java.util.*;
public class CilingElement_BinarySearch {
    public static void main(String[] args){
        int[] arr={2,3,5,6,7,15,18,19,22};
        int target=4;
        int res=Ceiling(arr,target);
        System.out.println(res);
    }
    public static int Ceiling(int[] arr,int target){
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
        return start;
    }
    
}
