class Solution {
    public boolean possiblyEquals(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();
        Boolean[][][] memo = new Boolean[n + 1][m + 1][2000];
        return dfs(0, 0, 0, s1, s2, memo);
    }

    private boolean dfs(int i, int j, int diff, String s1, String s2, Boolean[][][] memo) {
        int n = s1.length();
        int m = s2.length();

        if (i == n && j == m) {
            return diff == 0;
        }

        if (memo[i][j][diff + 1000] != null) {
            return memo[i][j][diff + 1000];
        }
        if (i < n && Character.isDigit(s1.charAt(i))) {
            int num = 0;
            for (int k = i; k < Math.min(i + 3, n) && Character.isDigit(s1.charAt(k)); k++) {
                num = num * 10 + (s1.charAt(k) - '0');
                if (dfs(k + 1, j, diff + num, s1, s2, memo)) {
                    return memo[i][j][diff + 1000] = true;
                }
            }
            return memo[i][j][diff + 1000] = false;
        }
        if (j < m && Character.isDigit(s2.charAt(j))) {
            int num = 0;
            for (int k = j; k < Math.min(j + 3, m) && Character.isDigit(s2.charAt(k)); k++) {
                num = num * 10 + (s2.charAt(k) - '0');
                if (dfs(i, k + 1, diff - num, s1, s2, memo)) {
                    return memo[i][j][diff + 1000] = true;
                }
            }
            return memo[i][j][diff + 1000] = false;
        }
        if (diff > 0) {
            if (j < m && dfs(i, j + 1, diff - 1, s1, s2, memo)) {
                return memo[i][j][diff + 1000] = true;
            }
        } else if (diff < 0) {
            if (i < n && dfs(i + 1, j, diff + 1, s1, s2, memo)) {
                return memo[i][j][diff + 1000] = true;
            }
        } else {
            if (i < n && j < m && s1.charAt(i) == s2.charAt(j)) {
                if (dfs(i + 1, j + 1, 0, s1, s2, memo)) {
                    return memo[i][j][diff + 1000] = true;
                }
            }
        }

        return memo[i][j][diff + 1000] = false;
    }
}
