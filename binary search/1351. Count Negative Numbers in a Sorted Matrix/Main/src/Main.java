public class Main {
    public static void main(String[] args) {
        int[][] grid = new int[][]{{4, 3, 2, -1}, {3, 2, 1, -1}, {1, 1, -1, -2}, {-1, -1, -2, -3}};
        Solution s = new Solution();
        System.out.println(s.countNegatives(grid));
    }
}

class Solution {
    public int countNegatives(int[][] grid) {
        int count = 0;
        for (int i=0;i<grid.length;i++){
            int left=0, right= grid[i].length-1;
            while (left <= right){
                int mid = (left+right)/2;
                if (grid[i][mid] > -1){
                    left = mid+1;
                }else {
                    right = mid-1;
                }
            }
            count += grid[i].length - left;
        }
        return count;
    }
}