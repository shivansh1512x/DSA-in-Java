class Solution {
    private Boolean[][][] memo;

    public boolean possiblyEquals(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();
        memo = new Boolean[n + 1][m + 1][2001];
        return dfs(s1, s2, 0, 0, 0);
    }

    private boolean dfs(String s1, String s2, int i, int j, int diff) {
        int n = s1.length();
        int m = s2.length();

        if (i == n && j == m) {
            return diff == 0;
        }

        Boolean cached = memo[i][j][diff + 1000];
        if (cached != null) {
            return cached;
        }

        boolean ans = false;

        if (i < n && Character.isDigit(s1.charAt(i))) {
            int num = 0;
            for (int p = i; p < n && p < i + 3 && Character.isDigit(s1.charAt(p)); p++) {
                num = num * 10 + (s1.charAt(p) - '0');
                if (dfs(s1, s2, p + 1, j, diff + num)) {
                    ans = true;
                    break;
                }
            }
        } else if (j < m && Character.isDigit(s2.charAt(j))) {
            int num = 0;
            for (int q = j; q < m && q < j + 3 && Character.isDigit(s2.charAt(q)); q++) {
                num = num * 10 + (s2.charAt(q) - '0');
                if (dfs(s1, s2, i, q + 1, diff - num)) {
                    ans = true;
                    break;
                }
            }
        } else if (diff < 0) {
            if (i < n && dfs(s1, s2, i + 1, j, diff + 1)) {
                ans = true;
            }
        } else if (diff > 0) {
            if (j < m && dfs(s1, s2, i, j + 1, diff - 1)) {
                ans = true;
            }
        } else {
            if (i < n && j < m && s1.charAt(i) == s2.charAt(j)) {
                ans = dfs(s1, s2, i + 1, j + 1, 0);
            }
        }

        memo[i][j][diff + 1000] = ans;
        return ans;
    }
}
