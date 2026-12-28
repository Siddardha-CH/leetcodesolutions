You are given an integer array lights of length n, representing positions 0 through n - 1 on a road.

For each position i:

If lights[i] = v, where v > 0, there is a working bulb at position i that illuminates every position from max(0, i - v) to min(n - 1, i + v), inclusive.
If lights[i] = 0, there is no working bulb at position i.
A position is visible if it is illuminated by at least one working bulb.

You may install additional bulbs at any positions. Each additional bulb installed at position j illuminates positions from max(0, j - 1) to min(n - 1, j + 1), inclusive.

Return the minimum number of additional bulbs required to make every position on the road visible.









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
        #  Date        : 2026-28-12                                               #
        #                                                                       #
        #########################################################################
        */
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] dat = new int[n]; // difference array technique
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int l = Math.max(0, i - lights[i]);
                int r = Math.min(n - 1, i + lights[i]);
                dat[l] += 1;
                if (r + 1 < n)
                    dat[r + 1] -= 1;
            }
        }
        for (int i = 1; i < n; i++)
            dat[i] += dat[i - 1];
        int ans = 0;
        int cnt = 0;
        for (int i = 0; i < n; i++) {
            if (dat[i] == 0)
                cnt += 1;
            else if (cnt > 0) {
                ans += (int) Math.ceil(cnt / 3.0);
                cnt = 0;
            }
        }
        if (cnt > 0) 
            ans += (int) Math.ceil(cnt / 3.0);
        return ans;
    }
}
