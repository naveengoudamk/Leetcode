class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);
                diff[left]++;
                diff[right + 1]--;
            }
        }

        boolean[] isLit = new boolean[n];
        int currentCoverage = 0;
        for (int i = 0; i < n; i++) {
            currentCoverage += diff[i];
            if (currentCoverage > 0) {
                isLit[i] = true;
            }
        }

        int addedBulbs = 0;
        int i = 0;
        while (i < n) {
            if (isLit[i]) {
                i++;
            } else {
                addedBulbs++;
                i += 3;
            }
        }

        return addedBulbs;
    }
}
