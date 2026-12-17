class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        int[] suffix = new int[n];

        if (n > 0) suffix[n - 1] = 1;
        if (n > 1) suffix[n - 2] = 2;

        for (int i = n - 3; i >= 0; i--) {
            long currDiff = (long) nums[i + 1] - nums[i];
            long nextDiff = (long) nums[i + 2] - nums[i + 1];

            if (currDiff == nextDiff) {
                suffix[i] = suffix[i + 1] + 1;
            } else {
                suffix[i] = 2;
            }
        }

        int[] len = new int[n];

        if (n > 0) len[0] = 1;
        if (n > 1) len[1] = 2;

        for (int i = 2; i < n; i++) {
            long prevDiff = (long) nums[i - 1] - nums[i - 2];
            long currDiff = (long) nums[i] - nums[i - 1];

            if (currDiff == prevDiff) {
                len[i] = len[i - 1] + 1;
            } else {
                len[i] = 2;
            }
        }

        int max = Math.min(n, 3); 
        for (int i = 0; i < n; i++) {
            if (i > 0) {
                max = Math.max(max, len[i - 1] + 1);
            }
            if (i < n - 1) {
                max = Math.max(max, suffix[i + 1] + 1);
            }
            if (i > 0 && i < n - 1) {
                long bridgeSpan = (long) nums[i + 1] - nums[i - 1];
                if (bridgeSpan % 2 == 0) {
                    long targetDiff = bridgeSpan / 2;
                    int bridgedLen = 3;

                    if (i > 1 && (long) nums[i - 1] - nums[i - 2] == targetDiff) {
                        bridgedLen += len[i - 1] - 1; 
                    }
                    if (i < n - 2 && (long) nums[i + 2] - nums[i + 1] == targetDiff) {
                        bridgedLen += suffix[i + 1] - 1; 
                    }

                    max = Math.max(max, bridgedLen);
                }
            }
        }
        return max;
    }
}
