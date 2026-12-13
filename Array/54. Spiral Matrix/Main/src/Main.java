import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int[][] matrix = new int[][]{
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };
        Solution s = new Solution();
        System.out.println(s.spiralOrder(matrix));
    }
}

//class Solution {
//    public List<Integer> spiralOrder(int[][] matrix) {
//        List<Integer> result = new ArrayList<>();
//        int total = matrix.length * matrix[0].length;
//        for (int start = 0;start<matrix.length;start++){
//            int i = start,j=start;
//            while (j<matrix[i].length-1-start && total != result.size()){
//                result.add(matrix[i][j++]);
//            }
//            while (i<matrix.length-1-start && total != result.size()){
//                result.add(matrix[i++][j]);
//            }
//            while (j>0+start && total != result.size()){
//                result.add(matrix[i][j--]);
//            }
//            while (i>0+start && total != result.size()){
//                result.add(matrix[i--][j]);
//            }
//        }
//        if(total != result.size()){
//            int index1 = matrix.length/2;
//            int index2 = matrix[index1].length/2;
//            result.add(matrix[index1][index2]);
//        }
//        return result;
//    }
//}

    class Solution {
        public List<Integer> spiralOrder(int[][] matrix) {
            List<Integer> list = new ArrayList<>();
            int total = matrix.length*matrix[0].length;
            for (int start = 0;start<matrix.length;start++){
                int i=start, j=start;
                while (j<matrix[i].length - 1 - start && total != list.size()){
                    list.add(matrix[i][j]);
                    j++;
                }
                while (i<matrix.length - 1 - start && total != list.size()){
                    list.add(matrix[i][j]);
                    i++;
                }
                while (j > start && total != list.size()){
                    list.add(matrix[i][j]);
                    j--;
                }
                while (i > start && total != list.size()){
                    list.add(matrix[i][j]);
                    i--;
                }
            }
            if(list.size() != total){
                int i = matrix[0].length/2;
                int j = matrix.length/2;
                list.add(matrix[i][j]);
            }
            return list;
        }
    }