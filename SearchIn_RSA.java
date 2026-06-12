public class SearchIn_RSA {
    public static void main(String[] args){
        int[] arr={15,20,25,29,30,36,76,6,8,9,12,14};
        int target=8;
        int res=Search(arr,target);
        System.out.println(res);   
    }
    public static int Search(int[] nums, int target) {
        //FIRST FIND THE PIVOT
        int pivot=Pivot(nums);
         if(pivot==-1){
            //NO ROTATION 
             BinarySearch(nums,0,nums.length-1,target);
         }
         if(nums[pivot]==target){
            return pivot;
         }
            int res=BinarySearch(nums,0,pivot,target);
            if(res!=-1){
                return res;
         }
         return BinarySearch(nums,pivot+1,nums.length-1,target);
        
    }
    public static int Pivot(int[] arr){
           int start=0;
           int end=arr.length-1;
           while(start<=end){
            int mid=start+(end-start)/2;
            if(arr[mid]>arr[mid+1]){
                return mid;
            }
            if(arr[mid]<arr[mid-1]){
                return mid-1;
            }
            if(arr[start]<arr[mid]){
                start=mid+1;
            }
            else{
                end=mid-1;
            }
           }
           return -1;

    }
    public static int BinarySearch(int[] arr,int start,int end,int target){
        while(start<=end){
            int mid=start+(end-start)/2;
            if(target==arr[mid]){
                return mid;
            }
            if(target>arr[mid]){
                start=mid+1;
            }
            else{
                end=mid-1;
            }
        }
        return -1;
    }
}
