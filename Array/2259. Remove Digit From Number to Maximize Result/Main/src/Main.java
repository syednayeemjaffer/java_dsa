//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        String number = "1232343"; //  122313
        char digit = '3';          //  123213
        Solution s = new Solution();// 123231
        System.out.println(s.removeDigit(number,digit));
    }
}

class Solution {
    public String removeDigit(String number, char digit) {

        int index = -1;

        for (int i = 0; i < number.length(); i++) {

            if (number.charAt(i) == digit) {

                index = i;

                if (i + 1 < number.length() &&
                        number.charAt(i + 1) > digit) {
                    break;
                }
            }
        }

        return number.substring(0, index) +
                number.substring(index + 1);
    }
}