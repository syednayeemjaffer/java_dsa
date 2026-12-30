public class Main {
    public static void main(String[] args) {
        int[] nums = new int[]{-2, -1, -1, -1,0,0, 2, 3};
        Solution s = new Solution();
        System.out.println(s.maximumCount(nums));
    }
}

class Solution {
    public int maximumCount(int[] nums) {
        int neg = binarySearch(nums,0);
        int pos = nums.length - binarySearch(nums,1);
        return Math.max(neg,pos);
    }
    private int binarySearch(int[] nums,int target){
        int left=0,right=nums.length-1;
        while (left <= right){
            int mid= (left+right)/2;
            if (nums[mid] < target){
                left = mid+1;
            }else {
                right = mid-1;
            }
        }
        return left;
    }
}