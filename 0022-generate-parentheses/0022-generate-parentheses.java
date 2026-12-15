
import java.util.*;

class Solution {

    // Check whether parentheses are valid
    public static boolean isValid(StringBuilder str) {

        int count = 0;

        for (int i = 0; i < str.length(); i++) {

            if (str.charAt(i) == '(') {
                count++;
            } else {
                count--;
            }

            if (count < 0) {
                return false;
            }
        }

        return count == 0;
    }

    // Recursion + Backtracking
    public static void solve(
        int n,
        StringBuilder str,
        List<String> list
    ) {

        // Base condition
        if (str.length() == 2 * n) {

            if (isValid(str)) {
                list.add(str.toString());
            }

            return;
        }

        // Pick '('
        str.append('(');
        solve(n, str, list);

        // Backtrack
        str.deleteCharAt(str.length() - 1);

        // Pick ')'
        str.append(')');
        solve(n, str, list);  // add kel ahe string madhe

        // Backtrack
        str.deleteCharAt(str.length() - 1);
    }

    public List<String> generateParenthesis(int n) {

        List<String> list = new ArrayList<>();
        StringBuilder str = new StringBuilder();

        solve(n, str, list);

        return list;
    }
}
