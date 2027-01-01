Given an integer array nums, find a subarray that has the largest product, and return the product.

The test cases are generated so that the answer will fit in a 32-bit integer.

Note that the product of an array with a single element is the value of that element.







class Solution {
    public int maxProduct(int[] nums) {
        /*
        #########################################################################
        #                                                                       #
        #  =============================================                      #
        #                  SIDDARDHA CHILUVERU                                  #
        #  =============================================                      #
        #                                                                       #
        #  Author      : Siddardha Chiluveru                                     #
        #  Description : Solution / Code / Project                                #
        #  Date        : 2027-01-01                                               #
        #                                                                       #
        #########################################################################
        */
        int n = nums.length;
        int ans = Integer.MIN_VALUE;
        int prefix = 1;
        for (int i : nums)
            ans = Math.max(ans, i);
        for (int i = 0; i < n; i++) {
            if (nums[i] == 0) 
                prefix = 1;
            else {
                prefix *= nums[i];
                ans = Math.max(ans, prefix);
            }
        }
        int suffix = 1;
        for (int i =  n - 1; i >= 0; i--) {
            if (nums[i] == 0) 
                suffix = 1;
            else {
                suffix *= nums[i];
                ans = Math.max(ans, suffix);
            }
        }
        return ans;
    }
}
