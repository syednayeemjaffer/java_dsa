import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        int [] nums = {};int target = 0;
        Solution s = new Solution();
        System.out.println(Arrays.toString(s.searchRange(nums,target)));
    }
}

//class Solution {
//    public int[] searchRange(int[] nums, int target) {
//        int first = firstSearch(nums,target,0,nums.length-1);
//        if(first == -1){
//            return new int[] {-1,-1};
//        }
//        int second = lastSearch(nums,target,first+1,nums.length-1);
//        return new int[] {first,second};
//    }
//    public int firstSearch(int []nums,int target,int low , int high){
//        int result = -1;
//        while (low<=high){
//            int mid = low + ((high - low)/2);
//            if(nums[mid] == target){
//                result = mid;
//                high = mid-1;
//            }
//            else if(nums[mid] > target){
//                high = mid-1;
//            }else {
//                low = mid +1;
//
//            }
//        }
//        return result;
//    }
//
//    public int lastSearch(int []nums,int target,int low , int high){
//        int result = -1;
//        while (low<=high){
//            int mid = low + ((high - low)/2);
//            if(nums[mid] == target){
//                result = mid;
//            }
//            if(nums[mid] > target){
//                high = mid-1;
//            }else {
//                low = mid +1;
//            }
//        }
//        return result;
//    }
//}

class Solution {
    public int[] searchRange(int[] nums, int target) {
        int []result = new int[2];
        result[0] = binarySearch(nums,target,true);
        if (result[0] == -1){
            return new int[]{-1,-1};
        }
        result[1] = binarySearch(nums,target,false);
        return result;
    }
    private int binarySearch(int[] nums, int target,boolean first){
        int left=0, right=nums.length-1;
        int value = -1;
        while (left <= right){
            int mid = (left + right) / 2;
            if (nums[mid] == target){
                value = mid;
                if (first){
                    right = mid-1;
                }else {
                    left = mid+1;
                }
            } else if (nums[mid] < target) {
                left = mid+1;
            }else {
                right = mid-1;
            }
        }
        return value;
    }
}
