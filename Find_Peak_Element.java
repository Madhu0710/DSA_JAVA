public class Find_Peak_Element {
    public static void main(String[] args){
        int[] arr={2,3,6,8,12,15,19,15,12,9,5};
         int res=findPeakElement(arr);
        System.out.println(res);
    }
    public static int findPeakElement(int[] nums) {
        int start=0,end=nums.length-1;
        while(start<=end){
            int mid=start+end/2;
            if(nums[mid]>nums[mid+1])
                end=mid;
            else
                start=mid+1;
        }
            return end;  
    }
}
