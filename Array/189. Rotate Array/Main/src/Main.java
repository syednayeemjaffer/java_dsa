import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
//        int nums[] = {1,2,3,4,5,6,7};//5,6,7,1,2,3,4
//        int k = 3;
        int[] nums = new int[]{-1, -100, 3, 99};
        int k = 2;
        Solution s = new Solution();
        s.rotate(nums,k);
        System.out.println(Arrays.toString(nums));
    }
}

//class Solution {
//    public void rotate(int[] nums, int k) {
//        int l = nums.length-1;
//        k = k % nums.length;
//        reverse(nums,0,l);
//        reverse(nums,0,k-1);
//        reverse(nums,k,l);
//
//
//    }
//
//    public static void reverse(int nums[],int k,int l){
//        int i = k;
//        int j = l;
//        while (i<j){
//            int temp = nums[i];
//            nums[i]=nums[j];
//            nums[j]=temp;
//            i++;
//            j--;
//        }
//    }
//}

class Solution {
    public void rotate(int[] nums, int k) {
        int l = nums.length -1;
        k = k % nums.length;
        reverse(nums,0,l);
        reverse(nums,0,k-1);
        reverse(nums,k,l);
    }
    private void reverse(int [] nums,int start,int end){
        int s = start,e = end;
        while (s<e){
            int temp = nums[s];
            nums[s] = nums[e];
            nums[e] = temp;
            s++;e--;
        }
    }
}
