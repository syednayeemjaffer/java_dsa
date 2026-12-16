import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int rowIndex = 4;
        Solution s = new Solution();
        System.out.println(s.getRow(rowIndex));
    }
}


class Solution {
    public List<Integer> getRow(int rowIndex) {
        List<Integer> result = new ArrayList<>();
        result.add(1);

        long previous = 1;
        for (int i = 1; i <= rowIndex; i++) {
            // Calculate the next Pascal's Triangle element
            long next = ( previous * (rowIndex - i + 1) )/ i;
            result.add((int) next);
            previous = next;
        }
        return result;
    }
}
