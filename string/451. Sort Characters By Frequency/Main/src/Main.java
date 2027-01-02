import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        String s = "tree";
        Solution sol = new Solution();
        System.out.println(sol.frequencySort(s));
    }
}

class Solution {
    public String frequencySort(String s) {
        char result[] = new char[s.length()];
        int freq[] = new int[128];

        for (char c : s.toCharArray()){
            freq[c]++;
        }

        int index=0;
        while (index<result.length){
            int max=0;
            char maxChar = 0;
            for (int i=0;i<128;i++){
                if(freq[i]>max){
                    max=freq[i];
                    maxChar=(char)i;
                }
            }
            while(max>0){
                result[index++]=maxChar;
                max--;
            }
            freq[maxChar] = 0;
        }
        return new String(result);
    }
}

//class Solution {
//    public String frequencySort(String s) {
//        int[] count = new int[128];
//        int maxCount = 0;
//
//        for (char c : s.toCharArray()){
//            count[c]++;
//            maxCount = Math.max(maxCount,count[c]);
//        }
//        List<Character>[] bucket = new ArrayList[maxCount+1];
//        for (int i=0; i < 128; i++){
//            if (count[i] > 0){
//                if (bucket[count[i]] == null){
//                    bucket[count[i]] = new ArrayList<>();
//                }
//                bucket[count[i]].add((char) i);
//            }
//        }
//        StringBuilder str = new StringBuilder();
//        for (int i=maxCount ; i>=1;i--){
//            if (bucket[i] != null){
//                for (char c : bucket[i]){
//                    for (int j=0; j<i;j++){
//                        str.append(c);
//                    }
//                }
//        }
//    }
//        return str.toString();
//    }
//}