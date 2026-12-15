import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int numRows = 5;
        Solution s = new Solution();
        System.out.println(s.generate(numRows));
    }
}
//        1
//     1     1
//    1   2   1
//1  3    3     1
//class Solution {
//    public List<List<Integer>> generate(int numRows) {
//        List<List<Integer>> result = new ArrayList<>();
//        for (int i = 0; i < numRows; i++) {
//            List<Integer> row = new ArrayList<>();
//            for (int j = 0; j <= i; j++) {
//                if (j == 0 || j == i) {
//                    row.add(1);
//                } else {
//                    row.add(result.get(i - 1).get(j - 1) + result.get(i - 1).get(j));
//                }
//            }
//            result.add(row);
//        }
//
//        return result;
//    }
//}

class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> result = new ArrayList<>();
        for (int i=0;i<numRows;i++){
            List<Integer> list = new ArrayList<>();
            for (int j=0;j<=i;j++){
                if (j == 0 || j == i){
                    list.add(1);
                }else {
                    list.add(result.get(i-1).get(j-1) + result.get(i-1).get(j));
                }
            }
            result.add(list);
        }
        return result;
    }
}