import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int[][] matrix = new int[][]{
                {0, 1, 2, 0},
                {3, 4, 5, 2},
                {1, 3, 1, 5}
        };
        Solution s = new Solution();
        s.setZeroes(matrix);
        System.out.println(Arrays.deepToString(matrix));

    }
}

class Solution {
    public void setZeroes(int[][] matrix) {
        int n=matrix.length;
        int m=matrix[0].length;
        boolean[] row = new boolean[n];
        boolean[] col = new boolean[m];

        for (int i = 0;i<n;i++){
            for (int j = 0;j<m; j++){
                if (matrix[i][j] == 0){
                    row[i]=true;
                    col[j]=true;
                }
            }
        }
        for (int i = 0;i<n;i++){
            for (int j=0;j<m;j++){
                if(row[i] || col[j]){
                    matrix[i][j] = 0;
                }
            }
        }

    }
}