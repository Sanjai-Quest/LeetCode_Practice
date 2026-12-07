package DP;

import java.util.ArrayList;
import java.util.*;

public class LongestWordsFromDictionary {

    public static String findLongestWord(String S, List<String> D) {
        String ans = "";
        for (String word : D) {
            int a = word.length(), b = ans.length();
            if (a < b || (a == b && word.compareTo(ans) > 0)) continue;
            int pos = -1;
            for (int i = 0; i < a; i++) {
                pos = S.indexOf(word.charAt(i), pos + 1);
                if (pos == -1) break;
            }
            if (pos != -1) ans = word;
        }
        return ans;
    }

    public static void main(String[] args) {
        String str = "abpcplea";
        List<String> s = new ArrayList<>(Arrays.asList("ale", "apple", "monkey", "plea"));
        System.out.println(findLongestWord(str, s));

    }


}
