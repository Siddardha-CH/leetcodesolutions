You are given a string s consisting of lowercase English letters, and an integer k.

Your task is to delete some (possibly none) of the characters in the string so that the number of distinct characters in the resulting string is at most k.

Return the minimum number of deletions required to achieve this.







class Solution {
        /*
        #########################################################################
        #                                                                       #
        #  =============================================                      #
        #                  SIDDARDHA CHILUVERU                                  #
        #  =============================================                      #
        #                                                                       #
        #  Author      : Siddardha Chiluveru                                     #
        #  Description : Solution / Code / Project                                #
        #  Date        : 2026-22-12                                               #
        #                                                                       #
        #########################################################################
        */
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        for (char c : s.toCharArray())
            freq[c - 'a'] += 1;
        int sum = 0;
        int cnt = 0;
        for (int i : freq) {
            sum += 0;
            if (i > 0)
                cnt += 1;
        }
        Arrays.sort(freq);
        if (k >= cnt)
            return 0;
        int ans = 0;
        for (int i : freq) {
            if (i > 0) {
                cnt -= 1;
                ans += i;
            }
            if (k >= cnt)
                return ans;
        }
        return ans;
    }
}
