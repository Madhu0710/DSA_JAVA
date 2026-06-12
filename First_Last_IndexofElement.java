import java.io.*;

public class First_Last_IndexofElement {

    public static void main(String[] args) {

        int[] arr = {1,3,5,7,9,12,16,19};
        int target = 9;

        int[] res = searchRange(arr, target);

        System.out.println(res[0] + " " + res[1]);
    }

    public static int[] searchRange(int[] nums, int target) {

        int[] res = {-1, -1};

        res[0] = SearchIndex(nums, target, true);
        res[1] = SearchIndex(nums, target, false);

        return res;
    }

    public static int SearchIndex(int[] nums, int target, boolean startindex) {

        int start = 0;
        int end = nums.length - 1;

        int ans = -1;

        while (start <= end) {

            int mid = start + (end - start) / 2;

            if (target < nums[mid]) {
                end = mid - 1;
            }

            else if (target > nums[mid]) {
                start = mid + 1;
            }

            else {

                ans = mid;

                if (startindex) {
                    end = mid - 1;
                }

                else {
                    start = mid + 1;
                }
            }
        }

        return ans;
    }
}