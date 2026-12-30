A distinct string is a string that is present only once in an array.

Given an array of strings arr, and an integer k, return the kth distinct string present in arr. If there are fewer than k distinct strings, return an empty string "".

Note that the strings are considered in the order in which they appear in the array.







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
        #  Date        : 2026-30-12                                               #
        #                                                                       #
        #########################################################################
        */
    public String kthDistinct(String[] arr, int k) {
        Map<String, Integer> map = new HashMap<>();
        for (String s : arr) 
            map.put(s, map.getOrDefault(s, 0) + 1);
        for (String s : arr)
            if (map.get(s) == 1) {
                if (k == 1)
                    return s;
                else
                    k -= 1;
            }
        return "";
    }
}
