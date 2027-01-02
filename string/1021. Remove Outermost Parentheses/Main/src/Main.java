public class Main {
    public static void main(String[] args) {
        String s = "(()())(())(()(()))";
//        String s = "()()";
        Solution sol = new Solution();
        System.out.println(sol.removeOuterParentheses(s));
    }
}

class Solution {
    public String removeOuterParentheses(String s) {
        StringBuilder ans = new StringBuilder();
        int count = 0;

        for (char c: s.toCharArray()){
            if (c == '('){
                if (count > 0){
                    ans.append(c);
                }
                count++;
            }else {
                count--;
                if (count > 0){
                    ans.append(c);
                }
            }
        }
        return ans.toString();
    }
}

//class Solution {
//    public String removeOuterParentheses(String s) {
//        StringBuilder str = new StringBuilder();
//        int i=0,j=1;
//        int count=0;
//        while (j < s.length()){
//            if (s.charAt(j) == ')' && count == 0){
//                str.append(s.substring(i+1,j));
//                i= ++j;
//            } else if (s.charAt(j) == '(') {
//                count++;
//            }else {
//                count--;
//            }
//            j++;
//        }
//        return str.toString();
//    }
//}