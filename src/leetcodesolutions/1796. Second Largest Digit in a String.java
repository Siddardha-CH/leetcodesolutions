Given an alphanumeric string s, return the second largest numerical digit that appears in s, or -1 if it does not exist.

An alphanumeric string is a string consisting of lowercase English letters and digits.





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
        #  Date        : 2027-01-02                                               #
        #                                                                       #
        #########################################################################
        */
    public int secondHighest(String s) {
        int[] k = new int[10];
        for (char c : s.toCharArray()) {
            if (c >= '0' && c <= '9')
                k[c - '0'] = 1;
        }
        int c = 0;
        for (int i = 9; i >= 0; i--)
            if (k[i] == 1) {
                if (c == 1)
                    return i;
                c += 1;
            }
        return -1;
    }
}
