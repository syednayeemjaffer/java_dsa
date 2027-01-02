import java.util.Arrays;
import java.util.HashMap;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        String s = "anagram", t = "nagaram";
        Solution sol = new Solution();
        System.out.println(sol.isAnagram(s,t));
    }
}

//class Solution {
//    public boolean isAnagram(String s, String t) {
//        char arr1[] =s.toCharArray();
//        char arr2[] =t.toCharArray();
//        Arrays.sort(arr1);
//        Arrays.sort(arr2);
//
//        return (new String(arr1).equals(new String(arr2)) ? true : false);
//    }
//}

//class Solution {
//    public boolean isAnagram(String s, String t) {
//        if (s.length() != t.length())
//            return false;
//        int[] arr1 = new int[256];
//        int[] arr2 = new int[256];
//
//        for (int i=0;i<s.length();i++){
//            arr1[s.charAt(i)] += 1;
//            arr2[t.charAt(i)] += 1;
//        }
//        return Arrays.equals(arr1,arr2);
//    }
//}
class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length())
            return false;
        int[] arr1 = new int[256];

        for (int i=0;i<s.length();i++){
            arr1[s.charAt(i)]++;
            arr1[t.charAt(i)]--;
        }
        for (int i : arr1){
            if (i != 0)
                return false;
        }
        return true;
    }
}