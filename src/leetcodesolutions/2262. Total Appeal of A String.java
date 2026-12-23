The appeal of a string is the number of distinct characters found in the string.

For example, the appeal of "abbca" is 3 because it has 3 distinct characters: 'a', 'b', and 'c'.
Given a string s, return the total appeal of all of its substrings.

A substring is a contiguous sequence of characters within a string.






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
        #  Date        : 2026-23-12                                               #
        #                                                                       #
        #########################################################################
        */
    public long appealSum(String s) {
        long ans = 0;
        int[] recent = new int[26];
        Arrays.fill(recent, -1);
        for (int i = 0; i < s.length(); i++) {
            int c = s.charAt(i) - 'a';
            int l = i - recent[c];
            int r = s.length() - i;
            long k = (long)l * r;
            ans += k;
            recent[c] = i;
        }
        return ans;
    }
}
