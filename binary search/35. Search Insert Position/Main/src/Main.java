public class Main {
    public static void main(String[] args) {
        int [] nums = {1,3,5,6};int target = 7;
        Solution s = new Solution();

        System.out.println(s.searchInsert(nums,target));
    }
}


class Solution {
    public int searchInsert(int[] nums, int target) {
        int left=0,right=nums.length-1;
        while (left<=right){
            int mid = (left+right)/2;

            if (nums[mid] == target){
                return mid;
            } else if (nums[mid] > target) {
                right = mid-1;
            } else {
                left = mid+1;
            }
        }
        return left;
    }
}