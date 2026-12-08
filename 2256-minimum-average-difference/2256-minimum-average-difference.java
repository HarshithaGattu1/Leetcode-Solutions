class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;

        long totalSum = 0;
        int ind = -1;
        for(int num : nums) {
            totalSum += (long)num;
        }

        long diff = Long.MAX_VALUE;
        long leftSum = 0;
        long rightSum = 0;
        for(int i=0;i<n;i++) {
            leftSum += (long)nums[i];
            rightSum = totalSum - leftSum;

            long leftAvg = leftSum/(i+1);
            long rightAvg = 0;
            if(i != n-1) {
                rightAvg = rightSum/(n-i-1);
            }

            long currDiff = Math.abs(leftAvg - rightAvg);
            if(currDiff < diff) {
                diff = currDiff;
                ind = i;
            }
        }

        return ind;
    }
}