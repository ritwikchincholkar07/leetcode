
import java.util.*;

class Solution {
    public List<String> letterCombinations(String digits) {

        String[] map = {
            "", "", "abc", "def", "ghi",
            "jkl", "mno", "pqrs", "tuv", "wxyz"
        };

        List<String> ans = new ArrayList<>();

        if (digits.length() == 0) return ans;

        ans.add("");

        for (char digit : digits.toCharArray()) {

            List<String> temp = new ArrayList<>();

            for (String s : ans) {
                for (char ch : map[digit - '0'].toCharArray()) {
                    temp.add(s + ch);
                }
            }

            ans = temp;
        }

        return ans;
    }
}
