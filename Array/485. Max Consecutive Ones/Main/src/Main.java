//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int []nums = {1,1,0,1,1,1};
        Solution s = new Solution();
        System.out.println(s.findMaxConsecutiveOnes(nums));
    }
}

class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int max = 0;
        int current = 0;

        for (int num : nums){
            if (num == 1){
                current++;
            }else {
                max = Math.max(current,max);
                current = 0;
            }
        }
        return Math.max(current,max);
    }
}