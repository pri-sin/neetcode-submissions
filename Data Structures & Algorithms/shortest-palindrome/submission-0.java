class Solution {
    public String shortestPalindrome(String s) {
        final long B = 131, MOD = 1_000_000_007L;
        int n = s.length();
        long fwd = 0, rev = 0, pow = 1;
        int[] cand = new int[n];   // indices where the hashes matched
        int cnt = 0;

        for (int i = 0; i < n; i++) {
            long c = s.charAt(i);
            fwd = (fwd * B + c) % MOD;
            rev = (rev + c * pow) % MOD;
            pow = (pow * B) % MOD;
            if (fwd == rev) cand[cnt++] = i;
        }

        // Verify from the longest candidate down; stop at the first real palindrome
        int longestPalPrefix = 0;
        for (int k = cnt - 1; k >= 0; k--) {
            if (isPalindrome(s, cand[k])) {
                longestPalPrefix = cand[k] + 1;
                break;
            }
        }

        String tail = s.substring(longestPalPrefix);
        return new StringBuilder(tail).reverse().toString() + s;
    }

    private boolean isPalindrome(String s, int end) {
        int l = 0, r = end;
        while (l < r) if (s.charAt(l++) != s.charAt(r--)) return false;
        return true;
    }
}