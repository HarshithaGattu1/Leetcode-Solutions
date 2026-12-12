class Solution {
    public long maxProduct(int[] nums) {
        int max1 = Integer.MIN_VALUE;
        int max2 = Integer.MIN_VALUE;
        for(int num : nums) {
            // if((num < 0 && num * -1 > max1) || num > max1) {
            //     max2 = max1;
            //     max1 = num;
            // }
            // else if((num < 0 && num * -1 > max2) || num > max2) {
            //     max2 = num;
            // }

            if((num < 0 && num * -1 > max1) || num > max1) {
                max2 = max1;
                if(num < 0) {
                    max1 = -num;
                }
                else {
                    max1 = num;
                }
            }
            else if((num < 0 && num * -1 > max2) || num > max2) {
                if(num < 0) max2 =-num;
                else max2 = num;
            }
        }
        if(max1 == 0 || max2 == 0) {
            return 0;
        }

        long ans = (long)max1 * max2 * 100000;
        return ans;
    }
}