import java.io.*;
public class BinarySearch_OrderAgnostic {
    public static void main(String[] args){
        int[] arr={2,5,6,9,10,23,45,67,89,90,1003};
        int target=100;
       int res= binarySearch(arr,target);
       System.out.println(res);
    }
    public static int binarySearch(int[] arr,int target){
        int start=0;
        int end=arr.length-1;
        if(arr[start]<arr[end])
           return AscBinarySearch(arr,start,end,target);
        
        else
             return DescBinarySearch(arr,start,end,target);
    }
            
        public static int  AscBinarySearch(int arr[],int start,int end,int target){
            while(start<=end){
           int mid=start+(end-start)/2;
           if(arr[mid]==target){
            return mid;
           }
           else if(arr[mid]<target){
            start=mid+1;
           }
           else{
            end=mid-1;
           }
            }
            return -1;
        } 
         public static int  DescBinarySearch(int arr[],int start,int end,int target){
            while(start<=end){
           int mid=start+(end-start)/2;
           if(arr[mid]==target){
            return mid;
           }
           else if(arr[mid]<target){
            end=mid-1;
           }
           else{
             start=mid+1;
           }
            }
            return -1;     
        }
        }

    
    

