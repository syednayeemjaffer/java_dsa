import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int[][] mat = new int[][]{{1,1},{0,1}};
        int[][] target = new int[][]{{1, 1}, { 1,0}};
        Solution s = new Solution();
        System.out.println(s.findRotation(mat,target));
    }
}

class Solution {
    public boolean findRotation(int[][] mat, int[][] target) {

        for (int rotate = 0; rotate < 4; rotate++) {

            if (Arrays.deepEquals(mat, target)) {
                return true;
            }

            rotateFun(mat);
        }

        return false;
    }
    public void rotateFun(int[][] matrix) {
        for (int i = 0;i<matrix.length;i++){
            int j = i+1;
            while (j < matrix.length){
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
                j++;
            }
        }

        for (int i=0;i<matrix.length;i++){
            reverse(matrix[i]);
        }
    }
    public void reverse(int[] arr){
        int i =0,j=arr.length-1;
        while (i<j){
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;j--;
        }
    }
}