class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length(), m = t.length();

        // pre[i]: minimal prefix length of t needed to match s[0..i-1]
        int[] pre = new int[n + 1];
        java.util.Arrays.fill(pre, Integer.MAX_VALUE);
        pre[0] = 0;
        int j = 0;
        for (int i = 0; i < n; i++) {
            while (j < m && t.charAt(j) != s.charAt(i)) j++;
            if (j == m) break;
            j++;
            pre[i + 1] = j;
        }

        // suf[i]: latest start index in t such that s[i..n-1] matches t[suf[i]..]
        int[] suf = new int[n + 1];
        java.util.Arrays.fill(suf, Integer.MIN_VALUE);
        suf[n] = m;
        j = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && t.charAt(j) != s.charAt(i)) j--;
            if (j < 0) break;
            suf[i] = j;
            j--;
        }

        // Change s[i]: it needs a free position p in t with pre[i] <= p < suf[i+1]
        for (int i = 0; i < n; i++) {
            if (pre[i] < suf[i + 1]) return true;
        }
        return false;
    }
}