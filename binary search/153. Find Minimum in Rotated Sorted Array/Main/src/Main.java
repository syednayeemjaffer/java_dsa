//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int nums[] = {1,1,1,1,1,1};
        Solution s = new Solution();
        System.out.println(s.findMin(nums));
    }
}

class Solution {
    public int findMin(int[] nums) {
        int left =0, right = nums.length -1;

        while (left<right){
            int mid = (left + right) / 2;
            if (nums[mid] < nums[right]){
                right = mid;
            }else {
                left = mid+1;
            }
        }
        return nums[left];
    }
}