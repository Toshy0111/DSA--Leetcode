
import java.util.*;

class Solution {

    int[][][] memo = new int[41][41][2001];

    public boolean solve(int i, int j, int diff, String s1, String s2) {

        if(i == s1.length() && j == s2.length()) {
            return diff == 0;
        }

        int d = diff + 1000;

        if(memo[i][j][d] != -1) {
            return memo[i][j][d] == 1;
        }

        // Digits in s1
        if(i < s1.length() && Character.isDigit(s1.charAt(i))) {

            int num = 0;

            for(int k = i; k < s1.length() && k < i + 3 &&
                Character.isDigit(s1.charAt(k)); k++) {

                num = num * 10 + (s1.charAt(k) - '0');

                if(solve(k + 1, j, diff + num, s1, s2)) {
                    memo[i][j][d] = 1;
                    return true;
                }
            }
        }

        // Digits in s2
        if(j < s2.length() && Character.isDigit(s2.charAt(j))) {

            int num = 0;

            for(int k = j; k < s2.length() && k < j + 3 &&
                Character.isDigit(s2.charAt(k)); k++) {

                num = num * 10 + (s2.charAt(k) - '0');

                if(solve(i, k + 1, diff - num, s1, s2)) {
                    memo[i][j][d] = 1;
                    return true;
                }
            }
        }

        // Consume extra characters from s2
        if(diff > 0 && j < s2.length() &&
            Character.isLetter(s2.charAt(j))) {

            if(solve(i, j + 1, diff - 1, s1, s2)) {
                memo[i][j][d] = 1;
                return true;
            }
        }

        // Consume extra characters from s1
        if(diff < 0 && i < s1.length() &&
            Character.isLetter(s1.charAt(i))) {

            if(solve(i + 1, j, diff + 1, s1, s2)) {
                memo[i][j][d] = 1;
                return true;
            }
        }

        // Both sides balanced: compare letters
        if(diff == 0 && i < s1.length() && j < s2.length() &&
            s1.charAt(i) == s2.charAt(j)) {

            if(solve(i + 1, j + 1, diff, s1, s2)) {
                memo[i][j][d] = 1;
                return true;
            }
        }

        memo[i][j][d] = 0;
        return false;
    }

    public boolean possiblyEquals(String s1, String s2) {

        for(int i = 0; i < 41; i++) {
            for(int j = 0; j < 41; j++) {
                Arrays.fill(memo[i][j], -1);
            }
        }

        return solve(0, 0, 0, s1, s2);
    }
}
