import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int[] nums = new int[]{0};
        Solution s = new Solution();
        System.out.println(Arrays.toString(s.sortArrayByParity(nums)));
    }
}

class Solution {
    public int[] sortArrayByParity(int[] nums) {
        int i=0, j=nums.length-1;
        while (i<j){
            if (nums[i] % 2 != 0){
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
                j--;
                continue;
            }
            i++;
        }
        return nums;
    }
}