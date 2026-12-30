import java.util.HashMap;

public class Main {
    public static void main(String[] args) {
        String s = "badc";
        String t = "baba";
        Solution sol = new Solution();
        System.out.println(sol.isIsomorphic(s,t));
    }
}

//class Solution {
//    public boolean isIsomorphic(String s, String t) {
//        HashMap<Character,Character> map = new HashMap<>();
//        for (int i = 0;i<s.length();i++){
//            if(!map.containsKey(s.charAt(i)) && !map.containsValue(t.charAt(i))){
//                map.put(s.charAt(i),t.charAt(i));
//            }else if (map.get(s.charAt(i)) == null || map.get(s.charAt(i)) != t.charAt(i)){
//                return false;
//            }
//        }
//        return true;
//    }
//}

class Solution {
    public boolean isIsomorphic(String s, String t) {
        int[] mapS = new int[256];
        int[] mapT = new int[256];
        int n = s.length();

        for (int i = 0; i < n; i++) {
            char c1 = s.charAt(i);
            char c2 = t.charAt(i);

            // Check if the last seen positions of both characters match
            if (mapS[c1] != mapT[c2]) {
                return false;
            }

            // Store i + 1 (to distinguish from the default array value 0)
            mapS[c1] = i + 1;
            mapT[c2] = i + 1;
        }

        return true;
    }
}